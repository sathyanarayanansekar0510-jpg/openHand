package com.typebot.service;

import com.typebot.dto.TypebotDto;
import com.typebot.model.Typebot;
import com.typebot.model.PublicTypebot;
import com.typebot.repository.TypebotRepository;
import com.typebot.repository.ResultRepository;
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
 * Service class for Typebot entity operations.
 */
@Service
@Transactional
public class TypebotService {

    private final TypebotRepository typebotRepository;
    private final ResultRepository resultRepository;

    @Autowired
    public TypebotService(TypebotRepository typebotRepository, ResultRepository resultRepository) {
        this.typebotRepository = typebotRepository;
        this.resultRepository = resultRepository;
    }

    /**
     * Create a new typebot.
     */
    public TypebotDto createTypebot(String workspaceId, TypebotDto.CreateTypebotRequest request) {
        Typebot typebot = new Typebot();
        typebot.setId(UUID.randomUUID().toString());
        typebot.setName(request.getName());
        typebot.setVersion("6"); // Default version
        typebot.setWorkspaceId(workspaceId);
        typebot.setFolderId(request.getFolderId());
        typebot.setIcon(request.getIcon());
        typebot.setIsArchived(false);
        typebot.setIsClosed(false);
        typebot.setGroups(request.getGroups());
        typebot.setVariables(request.getVariables());
        typebot.setTheme(request.getTheme());
        typebot.setSettings(request.getSettings());
        typebot.setCreatedAt(LocalDateTime.now());
        typebot.setUpdatedAt(LocalDateTime.now());

        Typebot savedTypebot = typebotRepository.save(typebot);
        return convertToDto(savedTypebot);
    }

    /**
     * Get typebot by ID.
     */
    @Transactional(readOnly = true)
    public Optional<TypebotDto> getTypebotById(String id) {
        return typebotRepository.findById(id).map(this::convertToDto);
    }

    /**
     * Get typebot by public ID.
     */
    @Transactional(readOnly = true)
    public Optional<TypebotDto> getTypebotByPublicId(String publicId) {
        return typebotRepository.findByPublicId(publicId).map(this::convertToDto);
    }

    /**
     * Update typebot.
     */
    public TypebotDto updateTypebot(String id, TypebotDto.UpdateTypebotRequest request) {
        Typebot typebot = typebotRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Typebot not found with id: " + id));

        if (request.getName() != null) {
            typebot.setName(request.getName());
        }
        if (request.getFolderId() != null) {
            typebot.setFolderId(request.getFolderId());
        }
        if (request.getIcon() != null) {
            typebot.setIcon(request.getIcon());
        }
        if (request.getIsArchived() != null) {
            typebot.setIsArchived(request.getIsArchived());
        }
        if (request.getIsClosed() != null) {
            typebot.setIsClosed(request.getIsClosed());
        }
        if (request.getGroups() != null) {
            typebot.setGroups(request.getGroups());
        }
        if (request.getEvents() != null) {
            typebot.setEvents(request.getEvents());
        }
        if (request.getVariables() != null) {
            typebot.setVariables(request.getVariables());
        }
        if (request.getEdges() != null) {
            typebot.setEdges(request.getEdges());
        }
        if (request.getTheme() != null) {
            typebot.setTheme(request.getTheme());
        }
        if (request.getSettings() != null) {
            typebot.setSettings(request.getSettings());
        }

        typebot.setUpdatedAt(LocalDateTime.now());
        Typebot savedTypebot = typebotRepository.save(typebot);
        return convertToDto(savedTypebot);
    }

    /**
     * Delete typebot.
     */
    public void deleteTypebot(String id) {
        if (!typebotRepository.existsById(id)) {
            throw new IllegalArgumentException("Typebot not found with id: " + id);
        }
        typebotRepository.deleteById(id);
    }

    /**
     * Get typebots by workspace.
     */
    @Transactional(readOnly = true)
    public List<TypebotDto> getTypebotsByWorkspace(String workspaceId) {
        return typebotRepository.findByWorkspaceId(workspaceId)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get typebots by workspace with pagination.
     */
    @Transactional(readOnly = true)
    public Page<TypebotDto> getTypebotsByWorkspace(String workspaceId, Pageable pageable) {
        return typebotRepository.findByWorkspaceId(workspaceId, pageable)
                .map(this::convertToDto);
    }

    /**
     * Search typebots by multiple criteria.
     */
    @Transactional(readOnly = true)
    public Page<TypebotDto> searchTypebots(String workspaceId, String name, Boolean isArchived, 
                                          String folderId, Boolean isPublished, Pageable pageable) {
        return typebotRepository.findByMultipleCriteria(workspaceId, name, isArchived, folderId, isPublished, pageable)
                .map(this::convertToDto);
    }

    /**
     * Get typebots by folder.
     */
    @Transactional(readOnly = true)
    public List<TypebotDto> getTypebotsByFolder(String folderId) {
        return typebotRepository.findByFolderId(folderId)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Get root level typebots (no folder).
     */
    @Transactional(readOnly = true)
    public List<TypebotDto> getRootTypebotsByWorkspace(String workspaceId) {
        return typebotRepository.findRootTypebotsByWorkspace(workspaceId)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Publish typebot.
     */
    public TypebotDto publishTypebot(String id, TypebotDto.PublishTypebotRequest request) {
        Typebot typebot = typebotRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Typebot not found with id: " + id));

        // Generate public ID if not exists
        if (typebot.getPublicId() == null) {
            typebot.setPublicId(generatePublicId());
        }

        if (request.getCustomDomain() != null) {
            typebot.setCustomDomain(request.getCustomDomain());
        }

        typebot.setUpdatedAt(LocalDateTime.now());
        Typebot savedTypebot = typebotRepository.save(typebot);

        // TODO: Create/update PublicTypebot entity
        
        return convertToDto(savedTypebot);
    }

    /**
     * Unpublish typebot.
     */
    public TypebotDto unpublishTypebot(String id) {
        Typebot typebot = typebotRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Typebot not found with id: " + id));

        typebot.setPublicId(null);
        typebot.setCustomDomain(null);
        typebot.setUpdatedAt(LocalDateTime.now());
        
        Typebot savedTypebot = typebotRepository.save(typebot);
        return convertToDto(savedTypebot);
    }

    /**
     * Archive typebot.
     */
    public TypebotDto archiveTypebot(String id) {
        Typebot typebot = typebotRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Typebot not found with id: " + id));

        typebot.setIsArchived(true);
        typebot.setUpdatedAt(LocalDateTime.now());
        
        Typebot savedTypebot = typebotRepository.save(typebot);
        return convertToDto(savedTypebot);
    }

    /**
     * Restore typebot from archive.
     */
    public TypebotDto restoreTypebot(String id) {
        Typebot typebot = typebotRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Typebot not found with id: " + id));

        typebot.setIsArchived(false);
        typebot.setUpdatedAt(LocalDateTime.now());
        
        Typebot savedTypebot = typebotRepository.save(typebot);
        return convertToDto(savedTypebot);
    }

    /**
     * Duplicate typebot.
     */
    public TypebotDto duplicateTypebot(String id, String newName) {
        Typebot originalTypebot = typebotRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Typebot not found with id: " + id));

        Typebot duplicatedTypebot = new Typebot();
        duplicatedTypebot.setId(UUID.randomUUID().toString());
        duplicatedTypebot.setName(newName != null ? newName : originalTypebot.getName() + " (Copy)");
        duplicatedTypebot.setVersion(originalTypebot.getVersion());
        duplicatedTypebot.setWorkspaceId(originalTypebot.getWorkspaceId());
        duplicatedTypebot.setFolderId(originalTypebot.getFolderId());
        duplicatedTypebot.setIcon(originalTypebot.getIcon());
        duplicatedTypebot.setIsArchived(false);
        duplicatedTypebot.setIsClosed(originalTypebot.getIsClosed());
        duplicatedTypebot.setGroups(originalTypebot.getGroups());
        duplicatedTypebot.setEvents(originalTypebot.getEvents());
        duplicatedTypebot.setVariables(originalTypebot.getVariables());
        duplicatedTypebot.setEdges(originalTypebot.getEdges());
        duplicatedTypebot.setTheme(originalTypebot.getTheme());
        duplicatedTypebot.setSettings(originalTypebot.getSettings());
        duplicatedTypebot.setCreatedAt(LocalDateTime.now());
        duplicatedTypebot.setUpdatedAt(LocalDateTime.now());

        Typebot savedTypebot = typebotRepository.save(duplicatedTypebot);
        return convertToDto(savedTypebot);
    }

    /**
     * Get typebot statistics.
     */
    @Transactional(readOnly = true)
    public TypebotStatistics getTypebotStatistics(String workspaceId) {
        Object[] stats = typebotRepository.getTypebotStatsByWorkspace(workspaceId);
        long total = (Long) stats[0];
        long published = (Long) stats[1];
        long archived = (Long) stats[2];
        
        return new TypebotStatistics(total, published, archived);
    }

    /**
     * Generate a unique public ID.
     */
    private String generatePublicId() {
        String publicId;
        do {
            publicId = UUID.randomUUID().toString().substring(0, 8);
        } while (typebotRepository.findByPublicId(publicId).isPresent());
        return publicId;
    }

    /**
     * Convert Typebot entity to DTO.
     */
    private TypebotDto convertToDto(Typebot typebot) {
        TypebotDto dto = new TypebotDto();
        dto.setId(typebot.getId());
        dto.setName(typebot.getName());
        dto.setVersion(typebot.getVersion());
        dto.setWorkspaceId(typebot.getWorkspaceId());
        dto.setFolderId(typebot.getFolderId());
        dto.setPublicId(typebot.getPublicId());
        dto.setCustomDomain(typebot.getCustomDomain());
        dto.setIcon(typebot.getIcon());
        dto.setIsArchived(typebot.getIsArchived());
        dto.setIsClosed(typebot.getIsClosed());
        dto.setGroups(typebot.getGroups());
        dto.setEvents(typebot.getEvents());
        dto.setVariables(typebot.getVariables());
        dto.setEdges(typebot.getEdges());
        dto.setTheme(typebot.getTheme());
        dto.setSettings(typebot.getSettings());
        dto.setCreatedAt(typebot.getCreatedAt());
        dto.setUpdatedAt(typebot.getUpdatedAt());

        // Add statistics
        if (typebot.getId() != null) {
            long totalResults = resultRepository.findByTypebotId(typebot.getId()).size();
            long completedResults = resultRepository.countCompletedByTypebot(typebot.getId());
            dto.setTotalResults(totalResults);
            dto.setCompletedResults(completedResults);
        }

        return dto;
    }

    /**
     * Typebot statistics DTO.
     */
    public static class TypebotStatistics {
        private final long totalTypebots;
        private final long publishedTypebots;
        private final long archivedTypebots;

        public TypebotStatistics(long totalTypebots, long publishedTypebots, long archivedTypebots) {
            this.totalTypebots = totalTypebots;
            this.publishedTypebots = publishedTypebots;
            this.archivedTypebots = archivedTypebots;
        }

        public long getTotalTypebots() { return totalTypebots; }
        public long getPublishedTypebots() { return publishedTypebots; }
        public long getArchivedTypebots() { return archivedTypebots; }
        public long getActiveTypebots() { return totalTypebots - archivedTypebots; }
        public double getPublishRate() { 
            return totalTypebots > 0 ? (double) publishedTypebots / totalTypebots * 100 : 0; 
        }
    }
}