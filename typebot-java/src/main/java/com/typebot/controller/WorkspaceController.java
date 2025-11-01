package com.typebot.controller;

import com.typebot.dto.WorkspaceDto;
import com.typebot.model.enums.Plan;
import com.typebot.security.CustomUserDetailsService;
import com.typebot.service.WorkspaceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Workspace operations.
 */
@RestController
@RequestMapping("/api/workspaces")
@Tag(name = "Workspaces", description = "Workspace management operations")
@CrossOrigin(origins = "*", maxAge = 3600)
public class WorkspaceController {

    @Autowired
    private WorkspaceService workspaceService;

    @Operation(summary = "Create a new workspace")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Workspace created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input"),
        @ApiResponse(responseCode = "401", description = "Not authenticated"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping
    public ResponseEntity<WorkspaceDto> createWorkspace(@Valid @RequestBody WorkspaceDto.CreateWorkspaceRequest request) {
        String userId = getCurrentUserId();
        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        WorkspaceDto createdWorkspace = workspaceService.createWorkspace(userId, request);
        return new ResponseEntity<>(createdWorkspace, HttpStatus.CREATED);
    }

    @Operation(summary = "Get workspace by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Workspace found"),
        @ApiResponse(responseCode = "404", description = "Workspace not found"),
        @ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/{id}")
    @PreAuthorize("@workspaceService.hasWorkspaceAccess(authentication.principal.id, #id)")
    public ResponseEntity<WorkspaceDto> getWorkspaceById(
            @Parameter(description = "Workspace ID") @PathVariable String id) {
        return workspaceService.getWorkspaceById(id)
                .map(workspace -> ResponseEntity.ok(workspace))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Update workspace")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Workspace updated successfully"),
        @ApiResponse(responseCode = "404", description = "Workspace not found"),
        @ApiResponse(responseCode = "403", description = "Access denied"),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    @PreAuthorize("@workspaceService.isWorkspaceAdmin(authentication.principal.id, #id)")
    public ResponseEntity<WorkspaceDto> updateWorkspace(
            @Parameter(description = "Workspace ID") @PathVariable String id,
            @Valid @RequestBody WorkspaceDto.UpdateWorkspaceRequest request) {
        try {
            WorkspaceDto updatedWorkspace = workspaceService.updateWorkspace(id, request);
            return ResponseEntity.ok(updatedWorkspace);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Delete workspace")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Workspace deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Workspace not found"),
        @ApiResponse(responseCode = "403", description = "Access denied")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("@workspaceService.isWorkspaceAdmin(authentication.principal.id, #id)")
    public ResponseEntity<Void> deleteWorkspace(
            @Parameter(description = "Workspace ID") @PathVariable String id) {
        try {
            workspaceService.deleteWorkspace(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Get workspaces for current user")
    @ApiResponse(responseCode = "200", description = "Workspaces retrieved successfully")
    @GetMapping("/my")
    public ResponseEntity<List<WorkspaceDto>> getMyWorkspaces() {
        String userId = getCurrentUserId();
        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        List<WorkspaceDto> workspaces = workspaceService.getWorkspacesForUser(userId);
        return ResponseEntity.ok(workspaces);
    }

    @Operation(summary = "Get all workspaces with pagination (admin only)")
    @ApiResponse(responseCode = "200", description = "Workspaces retrieved successfully")
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<WorkspaceDto>> getAllWorkspaces(
            @PageableDefault(size = 20) Pageable pageable) {
        Page<WorkspaceDto> workspaces = workspaceService.getAllWorkspaces(pageable);
        return ResponseEntity.ok(workspaces);
    }

    @Operation(summary = "Search workspaces by criteria (admin only)")
    @ApiResponse(responseCode = "200", description = "Workspaces retrieved successfully")
    @GetMapping("/search")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<WorkspaceDto>> searchWorkspaces(
            @Parameter(description = "Name filter") @RequestParam(required = false) String name,
            @Parameter(description = "Plan filter") @RequestParam(required = false) Plan plan,
            @Parameter(description = "Has Stripe customer filter") @RequestParam(required = false) Boolean hasStripeCustomer,
            @PageableDefault(size = 20) Pageable pageable) {
        Page<WorkspaceDto> workspaces = workspaceService.searchWorkspaces(name, plan, hasStripeCustomer, pageable);
        return ResponseEntity.ok(workspaces);
    }

    @Operation(summary = "Add member to workspace")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Member added successfully"),
        @ApiResponse(responseCode = "404", description = "Workspace or user not found"),
        @ApiResponse(responseCode = "403", description = "Access denied"),
        @ApiResponse(responseCode = "400", description = "Invalid input or user already member")
    })
    @PostMapping("/{id}/members")
    @PreAuthorize("@workspaceService.isWorkspaceAdmin(authentication.principal.id, #id)")
    public ResponseEntity<WorkspaceDto> addMemberToWorkspace(
            @Parameter(description = "Workspace ID") @PathVariable String id,
            @Valid @RequestBody WorkspaceDto.AddMemberRequest request) {
        try {
            WorkspaceDto workspace = workspaceService.addMemberToWorkspace(id, request);
            return ResponseEntity.ok(workspace);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Remove member from workspace")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Member removed successfully"),
        @ApiResponse(responseCode = "404", description = "Workspace or member not found"),
        @ApiResponse(responseCode = "403", description = "Access denied"),
        @ApiResponse(responseCode = "400", description = "Cannot remove last admin")
    })
    @DeleteMapping("/{id}/members/{userId}")
    @PreAuthorize("@workspaceService.isWorkspaceAdmin(authentication.principal.id, #id)")
    public ResponseEntity<WorkspaceDto> removeMemberFromWorkspace(
            @Parameter(description = "Workspace ID") @PathVariable String id,
            @Parameter(description = "User ID") @PathVariable String userId) {
        try {
            WorkspaceDto workspace = workspaceService.removeMemberFromWorkspace(id, userId);
            return ResponseEntity.ok(workspace);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Update member role in workspace")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Member role updated successfully"),
        @ApiResponse(responseCode = "404", description = "Workspace or member not found"),
        @ApiResponse(responseCode = "403", description = "Access denied"),
        @ApiResponse(responseCode = "400", description = "Invalid role or cannot change last admin")
    })
    @PutMapping("/{id}/members/{userId}/role")
    @PreAuthorize("@workspaceService.isWorkspaceAdmin(authentication.principal.id, #id)")
    public ResponseEntity<WorkspaceDto> updateMemberRole(
            @Parameter(description = "Workspace ID") @PathVariable String id,
            @Parameter(description = "User ID") @PathVariable String userId,
            @Parameter(description = "New role") @RequestParam String role) {
        try {
            WorkspaceDto workspace = workspaceService.updateMemberRole(id, userId, role);
            return ResponseEntity.ok(workspace);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Get workspace members")
    @ApiResponse(responseCode = "200", description = "Members retrieved successfully")
    @GetMapping("/{id}/members")
    @PreAuthorize("@workspaceService.hasWorkspaceAccess(authentication.principal.id, #id)")
    public ResponseEntity<List<WorkspaceDto.MemberDto>> getWorkspaceMembers(
            @Parameter(description = "Workspace ID") @PathVariable String id) {
        List<WorkspaceDto.MemberDto> members = workspaceService.getWorkspaceMembers(id);
        return ResponseEntity.ok(members);
    }

    @Operation(summary = "Get workspace statistics")
    @ApiResponse(responseCode = "200", description = "Statistics retrieved successfully")
    @GetMapping("/{id}/statistics")
    @PreAuthorize("@workspaceService.hasWorkspaceAccess(authentication.principal.id, #id)")
    public ResponseEntity<WorkspaceService.WorkspaceStatistics> getWorkspaceStatistics(
            @Parameter(description = "Workspace ID") @PathVariable String id) {
        WorkspaceService.WorkspaceStatistics statistics = workspaceService.getWorkspaceStatistics(id);
        return ResponseEntity.ok(statistics);
    }

    /**
     * Get current user ID from security context.
     */
    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }

        CustomUserDetailsService.UserPrincipal userPrincipal = 
            (CustomUserDetailsService.UserPrincipal) authentication.getPrincipal();
        return userPrincipal.getId();
    }
}