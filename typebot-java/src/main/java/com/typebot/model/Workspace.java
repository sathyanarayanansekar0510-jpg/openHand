package com.typebot.model;

import com.typebot.model.enums.Plan;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Workspace entity representing a workspace in the system.
 */
@Entity
@Table(name = "workspaces")
public class Workspace extends BaseEntity {

    @NotBlank
    @Size(max = 255)
    private String name;

    private String icon;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Plan plan = Plan.FREE;

    @Column(name = "stripe_id", unique = true)
    private String stripeId;

    @Column(name = "additional_chats_index")
    private Integer additionalChatsIndex = 0;

    @Column(name = "additional_storage_index")
    private Integer additionalStorageIndex = 0;

    @Column(name = "chats_limit_first_email_sent_at")
    private LocalDateTime chatsLimitFirstEmailSentAt;

    @Column(name = "storage_limit_first_email_sent_at")
    private LocalDateTime storageLimitFirstEmailSentAt;

    @Column(name = "chats_limit_second_email_sent_at")
    private LocalDateTime chatsLimitSecondEmailSentAt;

    @Column(name = "storage_limit_second_email_sent_at")
    private LocalDateTime storageLimitSecondEmailSentAt;

    @Column(name = "custom_chats_limit")
    private Integer customChatsLimit;

    @Column(name = "custom_storage_limit")
    private Integer customStorageLimit;

    @Column(name = "custom_seats_limit")
    private Integer customSeatsLimit;

    @Column(name = "is_quarantined")
    private Boolean isQuarantined = false;

    @Column(name = "is_suspended")
    private Boolean isSuspended = false;

    @Column(name = "is_past_due")
    private Boolean isPastDue = false;

    @Column(name = "is_verified")
    private Boolean isVerified;

    @Column(name = "chats_hard_limit")
    private Integer chatsHardLimit;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> settings;

    @Column(name = "last_activity_at")
    private LocalDateTime lastActivityAt;

    @Column(name = "inactive_first_email_sent_at")
    private LocalDateTime inactiveFirstEmailSentAt;

    @Column(name = "inactive_second_email_sent_at")
    private LocalDateTime inactiveSecondEmailSentAt;

    // Relationships
    @OneToMany(mappedBy = "workspace", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Credentials> credentials = new ArrayList<>();

    @OneToMany(mappedBy = "workspace", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustomDomain> customDomains = new ArrayList<>();

    @OneToMany(mappedBy = "workspace", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DashboardFolder> folders = new ArrayList<>();

    @OneToMany(mappedBy = "workspace", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MemberInWorkspace> members = new ArrayList<>();

    @OneToMany(mappedBy = "workspace", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Typebot> typebots = new ArrayList<>();

    @OneToMany(mappedBy = "workspace", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WorkspaceInvitation> invitations = new ArrayList<>();

    @OneToOne(mappedBy = "workspace", cascade = CascadeType.ALL, orphanRemoval = true)
    private ClaimableCustomPlan claimableCustomPlan;

    @OneToMany(mappedBy = "workspace", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ThemeTemplate> themeTemplates = new ArrayList<>();

    // Constructors
    public Workspace() {}

    public Workspace(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    public String getStripeId() {
        return stripeId;
    }

    public void setStripeId(String stripeId) {
        this.stripeId = stripeId;
    }

    public Integer getAdditionalChatsIndex() {
        return additionalChatsIndex;
    }

    public void setAdditionalChatsIndex(Integer additionalChatsIndex) {
        this.additionalChatsIndex = additionalChatsIndex;
    }

    public Integer getAdditionalStorageIndex() {
        return additionalStorageIndex;
    }

    public void setAdditionalStorageIndex(Integer additionalStorageIndex) {
        this.additionalStorageIndex = additionalStorageIndex;
    }

    public LocalDateTime getChatsLimitFirstEmailSentAt() {
        return chatsLimitFirstEmailSentAt;
    }

    public void setChatsLimitFirstEmailSentAt(LocalDateTime chatsLimitFirstEmailSentAt) {
        this.chatsLimitFirstEmailSentAt = chatsLimitFirstEmailSentAt;
    }

    public LocalDateTime getStorageLimitFirstEmailSentAt() {
        return storageLimitFirstEmailSentAt;
    }

    public void setStorageLimitFirstEmailSentAt(LocalDateTime storageLimitFirstEmailSentAt) {
        this.storageLimitFirstEmailSentAt = storageLimitFirstEmailSentAt;
    }

    public LocalDateTime getChatsLimitSecondEmailSentAt() {
        return chatsLimitSecondEmailSentAt;
    }

    public void setChatsLimitSecondEmailSentAt(LocalDateTime chatsLimitSecondEmailSentAt) {
        this.chatsLimitSecondEmailSentAt = chatsLimitSecondEmailSentAt;
    }

    public LocalDateTime getStorageLimitSecondEmailSentAt() {
        return storageLimitSecondEmailSentAt;
    }

    public void setStorageLimitSecondEmailSentAt(LocalDateTime storageLimitSecondEmailSentAt) {
        this.storageLimitSecondEmailSentAt = storageLimitSecondEmailSentAt;
    }

    public Integer getCustomChatsLimit() {
        return customChatsLimit;
    }

    public void setCustomChatsLimit(Integer customChatsLimit) {
        this.customChatsLimit = customChatsLimit;
    }

    public Integer getCustomStorageLimit() {
        return customStorageLimit;
    }

    public void setCustomStorageLimit(Integer customStorageLimit) {
        this.customStorageLimit = customStorageLimit;
    }

    public Integer getCustomSeatsLimit() {
        return customSeatsLimit;
    }

    public void setCustomSeatsLimit(Integer customSeatsLimit) {
        this.customSeatsLimit = customSeatsLimit;
    }

    public Boolean getIsQuarantined() {
        return isQuarantined;
    }

    public void setIsQuarantined(Boolean isQuarantined) {
        this.isQuarantined = isQuarantined;
    }

    public Boolean getIsSuspended() {
        return isSuspended;
    }

    public void setIsSuspended(Boolean isSuspended) {
        this.isSuspended = isSuspended;
    }

    public Boolean getIsPastDue() {
        return isPastDue;
    }

    public void setIsPastDue(Boolean isPastDue) {
        this.isPastDue = isPastDue;
    }

    public Boolean getIsVerified() {
        return isVerified;
    }

    public void setIsVerified(Boolean isVerified) {
        this.isVerified = isVerified;
    }

    public Integer getChatsHardLimit() {
        return chatsHardLimit;
    }

    public void setChatsHardLimit(Integer chatsHardLimit) {
        this.chatsHardLimit = chatsHardLimit;
    }

    public Map<String, Object> getSettings() {
        return settings;
    }

    public void setSettings(Map<String, Object> settings) {
        this.settings = settings;
    }

    public LocalDateTime getLastActivityAt() {
        return lastActivityAt;
    }

    public void setLastActivityAt(LocalDateTime lastActivityAt) {
        this.lastActivityAt = lastActivityAt;
    }

    public LocalDateTime getInactiveFirstEmailSentAt() {
        return inactiveFirstEmailSentAt;
    }

    public void setInactiveFirstEmailSentAt(LocalDateTime inactiveFirstEmailSentAt) {
        this.inactiveFirstEmailSentAt = inactiveFirstEmailSentAt;
    }

    public LocalDateTime getInactiveSecondEmailSentAt() {
        return inactiveSecondEmailSentAt;
    }

    public void setInactiveSecondEmailSentAt(LocalDateTime inactiveSecondEmailSentAt) {
        this.inactiveSecondEmailSentAt = inactiveSecondEmailSentAt;
    }

    // Relationship getters and setters
    public List<Credentials> getCredentials() {
        return credentials;
    }

    public void setCredentials(List<Credentials> credentials) {
        this.credentials = credentials;
    }

    public List<CustomDomain> getCustomDomains() {
        return customDomains;
    }

    public void setCustomDomains(List<CustomDomain> customDomains) {
        this.customDomains = customDomains;
    }

    public List<DashboardFolder> getFolders() {
        return folders;
    }

    public void setFolders(List<DashboardFolder> folders) {
        this.folders = folders;
    }

    public List<MemberInWorkspace> getMembers() {
        return members;
    }

    public void setMembers(List<MemberInWorkspace> members) {
        this.members = members;
    }

    public List<Typebot> getTypebots() {
        return typebots;
    }

    public void setTypebots(List<Typebot> typebots) {
        this.typebots = typebots;
    }

    public List<WorkspaceInvitation> getInvitations() {
        return invitations;
    }

    public void setInvitations(List<WorkspaceInvitation> invitations) {
        this.invitations = invitations;
    }

    public ClaimableCustomPlan getClaimableCustomPlan() {
        return claimableCustomPlan;
    }

    public void setClaimableCustomPlan(ClaimableCustomPlan claimableCustomPlan) {
        this.claimableCustomPlan = claimableCustomPlan;
    }

    public List<ThemeTemplate> getThemeTemplates() {
        return themeTemplates;
    }

    public void setThemeTemplates(List<ThemeTemplate> themeTemplates) {
        this.themeTemplates = themeTemplates;
    }
}