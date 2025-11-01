package com.typebot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Typebot entity representing a chatbot in the system.
 */
@Entity
@Table(name = "typebots", indexes = {
    @Index(name = "idx_typebot_workspace_id", columnList = "workspace_id"),
    @Index(name = "idx_typebot_archived_created", columnList = "is_archived, created_at")
})
public class Typebot extends BaseEntity {

    private String version;

    private String icon;

    @NotBlank
    @Size(max = 255)
    private String name;

    @Column(name = "folder_id")
    private String folderId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private List<Map<String, Object>> groups = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private List<Map<String, Object>> events;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private List<Map<String, Object>> variables = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private List<Map<String, Object>> edges = new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private Map<String, Object> theme;

    @Column(name = "selected_theme_template_id")
    private String selectedThemeTemplateId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private Map<String, Object> settings;

    @Column(name = "public_id", unique = true)
    private String publicId;

    @Column(name = "custom_domain", unique = true)
    private String customDomain;

    @Column(name = "workspace_id", nullable = false)
    private String workspaceId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "results_table_preferences", columnDefinition = "jsonb")
    private Map<String, Object> resultsTablePreferences;

    @Column(name = "is_archived")
    private Boolean isArchived = false;

    @Column(name = "is_closed")
    private Boolean isClosed = false;

    @Column(name = "whats_app_credentials_id")
    private String whatsAppCredentialsId;

    @Column(name = "risk_level")
    private Integer riskLevel;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "folder_id", insertable = false, updatable = false)
    private DashboardFolder folder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workspace_id", insertable = false, updatable = false)
    private Workspace workspace;

    @OneToMany(mappedBy = "typebot", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CollaboratorsOnTypebots> collaborators = new ArrayList<>();

    @OneToMany(mappedBy = "typebot", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Invitation> invitations = new ArrayList<>();

    @OneToOne(mappedBy = "typebot", cascade = CascadeType.ALL, orphanRemoval = true)
    private PublicTypebot publishedTypebot;

    @OneToMany(mappedBy = "typebot", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Result> results = new ArrayList<>();

    @OneToMany(mappedBy = "typebot", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Webhook> webhooks = new ArrayList<>();

    @OneToMany(mappedBy = "typebot", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BannedIp> bannedIps = new ArrayList<>();

    // Constructors
    public Typebot() {}

    public Typebot(String name, String workspaceId) {
        this.name = name;
        this.workspaceId = workspaceId;
    }

    // Getters and setters
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFolderId() {
        return folderId;
    }

    public void setFolderId(String folderId) {
        this.folderId = folderId;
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

    public String getSelectedThemeTemplateId() {
        return selectedThemeTemplateId;
    }

    public void setSelectedThemeTemplateId(String selectedThemeTemplateId) {
        this.selectedThemeTemplateId = selectedThemeTemplateId;
    }

    public Map<String, Object> getSettings() {
        return settings;
    }

    public void setSettings(Map<String, Object> settings) {
        this.settings = settings;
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

    public String getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
    }

    public Map<String, Object> getResultsTablePreferences() {
        return resultsTablePreferences;
    }

    public void setResultsTablePreferences(Map<String, Object> resultsTablePreferences) {
        this.resultsTablePreferences = resultsTablePreferences;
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

    public String getWhatsAppCredentialsId() {
        return whatsAppCredentialsId;
    }

    public void setWhatsAppCredentialsId(String whatsAppCredentialsId) {
        this.whatsAppCredentialsId = whatsAppCredentialsId;
    }

    public Integer getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(Integer riskLevel) {
        this.riskLevel = riskLevel;
    }

    // Relationship getters and setters
    public DashboardFolder getFolder() {
        return folder;
    }

    public void setFolder(DashboardFolder folder) {
        this.folder = folder;
    }

    public Workspace getWorkspace() {
        return workspace;
    }

    public void setWorkspace(Workspace workspace) {
        this.workspace = workspace;
    }

    public List<CollaboratorsOnTypebots> getCollaborators() {
        return collaborators;
    }

    public void setCollaborators(List<CollaboratorsOnTypebots> collaborators) {
        this.collaborators = collaborators;
    }

    public List<Invitation> getInvitations() {
        return invitations;
    }

    public void setInvitations(List<Invitation> invitations) {
        this.invitations = invitations;
    }

    public PublicTypebot getPublishedTypebot() {
        return publishedTypebot;
    }

    public void setPublishedTypebot(PublicTypebot publishedTypebot) {
        this.publishedTypebot = publishedTypebot;
    }

    public List<Result> getResults() {
        return results;
    }

    public void setResults(List<Result> results) {
        this.results = results;
    }

    public List<Webhook> getWebhooks() {
        return webhooks;
    }

    public void setWebhooks(List<Webhook> webhooks) {
        this.webhooks = webhooks;
    }

    public List<BannedIp> getBannedIps() {
        return bannedIps;
    }

    public void setBannedIps(List<BannedIp> bannedIps) {
        this.bannedIps = bannedIps;
    }
}