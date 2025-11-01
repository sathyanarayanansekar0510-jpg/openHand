package com.typebot.service;

import com.typebot.dto.WorkspaceDto;
import com.typebot.model.MemberInWorkspace;
import com.typebot.model.User;
import com.typebot.model.Workspace;
import com.typebot.model.enums.Plan;
import com.typebot.model.enums.WorkspaceRole;
import com.typebot.repository.MemberInWorkspaceRepository;
import com.typebot.repository.TypebotRepository;
import com.typebot.repository.UserRepository;
import com.typebot.repository.WorkspaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service class for Workspace entity operations.
 */
@Service
@Transactional
public class WorkspaceService {

    @Autowired
    private WorkspaceRepository workspaceRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MemberInWorkspaceRepository memberInWorkspaceRepository;

    @Autowired
    private TypebotRepository typebotRepository;

    /**
     * Create a new workspace.
     */
    public WorkspaceDto createWorkspace(String ownerId, WorkspaceDto.CreateWorkspaceRequest request) {
        // Verify owner exists
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + ownerId));

        Workspace workspace = new Workspace();
        workspace.setId(UUID.randomUUID().toString());
        workspace.setName(request.getName());
        workspace.setPlan(request.getPlan() != null ? request.getPlan() : Plan.FREE);
        workspace.setAdditionalChatsIndex(0);
        workspace.setAdditionalStorageIndex(0);
        workspace.setIsQuarantined(false);
        workspace.setCreatedAt(LocalDateTime.now());
        workspace.setUpdatedAt(LocalDateTime.now());

        Workspace savedWorkspace = workspaceRepository.save(workspace);

        // Add owner as ADMIN member
        MemberInWorkspace ownerMembership = new MemberInWorkspace();
        ownerMembership.setId(UUID.randomUUID().toString());
        ownerMembership.setUserId(ownerId);
        ownerMembership.setWorkspaceId(savedWorkspace.getId());
        ownerMembership.setRole(WorkspaceRole.ADMIN);
        ownerMembership.setCreatedAt(LocalDateTime.now());
        ownerMembership.setUpdatedAt(LocalDateTime.now());
        memberInWorkspaceRepository.save(ownerMembership);

        return convertToDto(savedWorkspace);
    }

    /**
     * Get workspace by ID.
     */
    @Transactional(readOnly = true)
    public Optional<WorkspaceDto> getWorkspaceById(String id) {
        return workspaceRepository.findById(id).map(this::convertToDto);
    }

    /**
     * Update workspace.
     */
    public WorkspaceDto updateWorkspace(String id, WorkspaceDto.UpdateWorkspaceRequest request) {
        Workspace workspace = workspaceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Workspace not found with id: " + id));

        if (request.getName() != null) {
            workspace.setName(request.getName());
        }
        if (request.getPlan() != null) {
            workspace.setPlan(request.getPlan());
        }
        if (request.getIsQuarantined() != null) {
            workspace.setIsQuarantined(request.getIsQuarantined());
        }

        workspace.setUpdatedAt(LocalDateTime.now());
        Workspace savedWorkspace = workspaceRepository.save(workspace);
        return convertToDto(savedWorkspace);
    }

    /**
     * Delete workspace.
     */
    public void deleteWorkspace(String id) {
        if (!workspaceRepository.existsById(id)) {
            throw new IllegalArgumentException("Workspace not found with id: " + id);
        }
        
        // Delete all members first
        List<MemberInWorkspace> members = memberInWorkspaceRepository.findByWorkspaceId(id);
        memberInWorkspaceRepository.deleteAll(members);
        
        // Delete workspace
        workspaceRepository.deleteById(id);
    }

    /**
     * Get workspaces for user.
     */
    @Transactional(readOnly = true)
    public List<WorkspaceDto> getWorkspacesForUser(String userId) {
        List<MemberInWorkspace> memberships = memberInWorkspaceRepository.findByUserId(userId);
        
        return memberships.stream()
                .map(membership -> workspaceRepository.findById(membership.getWorkspaceId()))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get all workspaces with pagination.
     */
    @Transactional(readOnly = true)
    public Page<WorkspaceDto> getAllWorkspaces(Pageable pageable) {
        return workspaceRepository.findAll(pageable).map(this::convertToDto);
    }

    /**
     * Search workspaces by criteria.
     */
    @Transactional(readOnly = true)
    public Page<WorkspaceDto> searchWorkspaces(String name, Plan plan, Boolean hasStripeCustomer, Pageable pageable) {
        return workspaceRepository.findByMultipleCriteria(name, plan, hasStripeCustomer, pageable)
                .map(this::convertToDto);
    }

    /**
     * Add member to workspace.
     */
    public WorkspaceDto addMemberToWorkspace(String workspaceId, WorkspaceDto.AddMemberRequest request) {
        // Verify workspace exists
        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new IllegalArgumentException("Workspace not found with id: " + workspaceId));

        // Find user by email
        User user = userRepository.findByEmailIgnoreCase(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("User not found with email: " + request.getEmail()));

        // Check if user is already a member
        if (memberInWorkspaceRepository.existsByUserIdAndWorkspaceId(user.getId(), workspaceId)) {
            throw new IllegalArgumentException("User is already a member of this workspace");
        }

        // Add member
        MemberInWorkspace membership = new MemberInWorkspace();
        membership.setId(UUID.randomUUID().toString());
        membership.setUserId(user.getId());
        membership.setWorkspaceId(workspaceId);
        membership.setRole(WorkspaceRole.valueOf(request.getRole().toUpperCase()));
        membership.setCreatedAt(LocalDateTime.now());
        membership.setUpdatedAt(LocalDateTime.now());
        memberInWorkspaceRepository.save(membership);

        return convertToDto(workspace);
    }

    /**
     * Remove member from workspace.
     */
    public WorkspaceDto removeMemberFromWorkspace(String workspaceId, String userId) {
        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new IllegalArgumentException("Workspace not found with id: " + workspaceId));

        MemberInWorkspace membership = memberInWorkspaceRepository.findByUserIdAndWorkspaceId(userId, workspaceId)
                .orElseThrow(() -> new IllegalArgumentException("User is not a member of this workspace"));

        // Don't allow removing the last admin
        List<MemberInWorkspace> admins = memberInWorkspaceRepository.findByWorkspaceIdAndRole(workspaceId, WorkspaceRole.ADMIN);
        if (membership.getRole() == WorkspaceRole.ADMIN && admins.size() == 1) {
            throw new IllegalArgumentException("Cannot remove the last admin from workspace");
        }

        memberInWorkspaceRepository.delete(membership);
        return convertToDto(workspace);
    }

    /**
     * Update member role in workspace.
     */
    public WorkspaceDto updateMemberRole(String workspaceId, String userId, String newRole) {
        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new IllegalArgumentException("Workspace not found with id: " + workspaceId));

        MemberInWorkspace membership = memberInWorkspaceRepository.findByUserIdAndWorkspaceId(userId, workspaceId)
                .orElseThrow(() -> new IllegalArgumentException("User is not a member of this workspace"));

        WorkspaceRole role = WorkspaceRole.valueOf(newRole.toUpperCase());
        
        // Don't allow changing the last admin to non-admin
        if (membership.getRole() == WorkspaceRole.ADMIN && role != WorkspaceRole.ADMIN) {
            List<MemberInWorkspace> admins = memberInWorkspaceRepository.findByWorkspaceIdAndRole(workspaceId, WorkspaceRole.ADMIN);
            if (admins.size() == 1) {
                throw new IllegalArgumentException("Cannot change role of the last admin");
            }
        }

        membership.setRole(role);
        membership.setUpdatedAt(LocalDateTime.now());
        memberInWorkspaceRepository.save(membership);

        return convertToDto(workspace);
    }

    /**
     * Get workspace members.
     */
    @Transactional(readOnly = true)
    public List<WorkspaceDto.MemberDto> getWorkspaceMembers(String workspaceId) {
        List<MemberInWorkspace> memberships = memberInWorkspaceRepository.findByWorkspaceId(workspaceId);
        
        return memberships.stream()
                .map(membership -> {
                    User user = userRepository.findById(membership.getUserId()).orElse(null);
                    if (user == null) return null;
                    
                    WorkspaceDto.MemberDto memberDto = new WorkspaceDto.MemberDto();
                    memberDto.setUserId(user.getId());
                    memberDto.setUserName(user.getName());
                    memberDto.setUserEmail(user.getEmail());
                    memberDto.setRole(membership.getRole().name());
                    memberDto.setJoinedAt(membership.getCreatedAt());
                    return memberDto;
                })
                .filter(member -> member != null)
                .collect(Collectors.toList());
    }

    /**
     * Check if user has access to workspace.
     */
    @Transactional(readOnly = true)
    public boolean hasWorkspaceAccess(String userId, String workspaceId) {
        return memberInWorkspaceRepository.existsByUserIdAndWorkspaceId(userId, workspaceId);
    }

    /**
     * Check if user is admin of workspace.
     */
    @Transactional(readOnly = true)
    public boolean isWorkspaceAdmin(String userId, String workspaceId) {
        Optional<MemberInWorkspace> membership = memberInWorkspaceRepository.findByUserIdAndWorkspaceId(userId, workspaceId);
        return membership.isPresent() && membership.get().getRole() == WorkspaceRole.ADMIN;
    }

    /**
     * Get workspace statistics.
     */
    @Transactional(readOnly = true)
    public WorkspaceStatistics getWorkspaceStatistics(String workspaceId) {
        long totalTypebots = typebotRepository.countByWorkspaceId(workspaceId);
        long totalMembers = memberInWorkspaceRepository.countByWorkspaceId(workspaceId);
        
        return new WorkspaceStatistics(totalTypebots, totalMembers);
    }

    /**
     * Convert Workspace entity to DTO.
     */
    private WorkspaceDto convertToDto(Workspace workspace) {
        WorkspaceDto dto = new WorkspaceDto();
        dto.setId(workspace.getId());
        dto.setName(workspace.getName());
        dto.setPlan(workspace.getPlan());
        dto.setStripeCustomerId(workspace.getStripeId());
        dto.setAdditionalChatsIndex(workspace.getAdditionalChatsIndex());
        dto.setAdditionalStorageIndex(workspace.getAdditionalStorageIndex());
        dto.setIsQuarantined(workspace.getIsQuarantined());
        dto.setCreatedAt(workspace.getCreatedAt());
        dto.setUpdatedAt(workspace.getUpdatedAt());

        // Add statistics
        if (workspace.getId() != null) {
            WorkspaceStatistics stats = getWorkspaceStatistics(workspace.getId());
            dto.setTotalTypebots(stats.getTotalTypebots());
            dto.setTotalMembers(stats.getTotalMembers());
        }

        return dto;
    }

    /**
     * Workspace statistics DTO.
     */
    public static class WorkspaceStatistics {
        private final long totalTypebots;
        private final long totalMembers;

        public WorkspaceStatistics(long totalTypebots, long totalMembers) {
            this.totalTypebots = totalTypebots;
            this.totalMembers = totalMembers;
        }

        public long getTotalTypebots() { return totalTypebots; }
        public long getTotalMembers() { return totalMembers; }
    }
}