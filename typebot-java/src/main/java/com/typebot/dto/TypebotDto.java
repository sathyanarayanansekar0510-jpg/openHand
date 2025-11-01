package com.typebot.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Data Transfer Object for Typebot entity.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TypebotDto {

    private String id;

    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name must not exceed 255 characters")
    private String name;

    private String version;
    private String workspaceId;
    private String folderId;
    private String publicId;
    private String customDomain;
    private String icon;
    private Boolean isArchived;
    private Boolean isClosed;
    private List<Map<String, Object>> groups;
    private List<Map<String, Object>> events;
    private List<Map<String, Object>> variables;
    private List<Map<String, Object>> edges;
    private Map<String, Object> theme;
    private Map<String, Object> settings;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Statistics
    private Long totalResults;
    private Long completedResults;

    // Constructors
    public TypebotDto() {}

    public TypebotDto(String id, String name, String workspaceId) {
        this.id = id;
        this.name = name;
        this.workspaceId = workspaceId;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
    }

    public String getFolderId() {
        return folderId;
    }

    public void setFolderId(String folderId) {
        this.folderId = folderId;
    }

    public String getPublicId() {
        return publicId;
    }

    public void setPublicId(String publicId) {
        this.publicId = publicId;
    }

    public String getCustomDomain() {
        return customDomain;
    }

    public void setCustomDomain(String customDomain) {
        this.customDomain = customDomain;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public Boolean getIsArchived() {
        return isArchived;
    }

    public void setIsArchived(Boolean isArchived) {
        this.isArchived = isArchived;
    }

    public Boolean getIsClosed() {
        return isClosed;
    }

    public void setIsClosed(Boolean isClosed) {
        this.isClosed = isClosed;
    }

    public List<Map<String, Object>> getGroups() {
        return groups;
    }

    public void setGroups(List<Map<String, Object>> groups) {
        this.groups = groups;
    }

    public List<Map<String, Object>> getEvents() {
        return events;
    }

    public void setEvents(List<Map<String, Object>> events) {
        this.events = events;
    }

    public List<Map<String, Object>> getVariables() {
        return variables;
    }

    public void setVariables(List<Map<String, Object>> variables) {
        this.variables = variables;
    }

    public List<Map<String, Object>> getEdges() {
        return edges;
    }

    public void setEdges(List<Map<String, Object>> edges) {
        this.edges = edges;
    }

    public Map<String, Object> getTheme() {
        return theme;
    }

    public void setTheme(Map<String, Object> theme) {
        this.theme = theme;
    }

    public Map<String, Object> getSettings() {
        return settings;
    }

    public void setSettings(Map<String, Object> settings) {
        this.settings = settings;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(Long totalResults) {
        this.totalResults = totalResults;
    }

    public Long getCompletedResults() {
        return completedResults;
    }

    public void setCompletedResults(Long completedResults) {
        this.completedResults = completedResults;
    }

    /**
     * DTO for typebot creation requests.
     */
    public static class CreateTypebotRequest {
        @NotBlank(message = "Name is required")
        private String name;

        private String folderId;
        private String icon;
        private List<Map<String, Object>> groups;
        private List<Map<String, Object>> variables;
        private Map<String, Object> theme;
        private Map<String, Object> settings;

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getFolderId() { return folderId; }
        public void setFolderId(String folderId) { this.folderId = folderId; }
        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }
        public List<Map<String, Object>> getGroups() { return groups; }
        public void setGroups(List<Map<String, Object>> groups) { this.groups = groups; }
        public List<Map<String, Object>> getVariables() { return variables; }
        public void setVariables(List<Map<String, Object>> variables) { this.variables = variables; }
        public Map<String, Object> getTheme() { return theme; }
        public void setTheme(Map<String, Object> theme) { this.theme = theme; }
        public Map<String, Object> getSettings() { return settings; }
        public void setSettings(Map<String, Object> settings) { this.settings = settings; }
    }

    /**
     * DTO for typebot update requests.
     */
    public static class UpdateTypebotRequest {
        private String name;
        private String folderId;
        private String icon;
        private Boolean isArchived;
        private Boolean isClosed;
        private List<Map<String, Object>> groups;
        private List<Map<String, Object>> events;
        private List<Map<String, Object>> variables;
        private List<Map<String, Object>> edges;
        private Map<String, Object> theme;
        private Map<String, Object> settings;

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getFolderId() { return folderId; }
        public void setFolderId(String folderId) { this.folderId = folderId; }
        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }
        public Boolean getIsArchived() { return isArchived; }
        public void setIsArchived(Boolean isArchived) { this.isArchived = isArchived; }
        public Boolean getIsClosed() { return isClosed; }
        public void setIsClosed(Boolean isClosed) { this.isClosed = isClosed; }
        public List<Map<String, Object>> getGroups() { return groups; }
        public void setGroups(List<Map<String, Object>> groups) { this.groups = groups; }
        public List<Map<String, Object>> getEvents() { return events; }
        public void setEvents(List<Map<String, Object>> events) { this.events = events; }
        public List<Map<String, Object>> getVariables() { return variables; }
        public void setVariables(List<Map<String, Object>> variables) { this.variables = variables; }
        public List<Map<String, Object>> getEdges() { return edges; }
        public void setEdges(List<Map<String, Object>> edges) { this.edges = edges; }
        public Map<String, Object> getTheme() { return theme; }
        public void setTheme(Map<String, Object> theme) { this.theme = theme; }
        public Map<String, Object> getSettings() { return settings; }
        public void setSettings(Map<String, Object> settings) { this.settings = settings; }
    }

    /**
     * DTO for publishing typebot.
     */
    public static class PublishTypebotRequest {
        private String customDomain;

        public String getCustomDomain() { return customDomain; }
        public void setCustomDomain(String customDomain) { this.customDomain = customDomain; }
    }
}