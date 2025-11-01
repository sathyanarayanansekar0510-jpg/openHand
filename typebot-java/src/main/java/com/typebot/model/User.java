package com.typebot.model;

import com.typebot.model.enums.GraphNavigation;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * User entity representing a user in the system.
 */
@Entity
@Table(name = "users")
public class User extends BaseEntity {

    @Column(name = "last_activity_at")
    private LocalDateTime lastActivityAt;

    @Size(max = 255)
    private String name;

    @Email
    @Column(unique = true)
    private String email;

    @Column(name = "email_verified")
    private LocalDateTime emailVerified;

    private String image;

    private String company;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "onboarding_categories", columnDefinition = "jsonb")
    private List<String> onboardingCategories = new ArrayList<>();

    private String referral;

    @Enumerated(EnumType.STRING)
    @Column(name = "graph_navigation")
    private GraphNavigation graphNavigation;

    @Column(name = "preferred_app_appearance")
    private String preferredAppAppearance;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "displayed_in_app_notifications", columnDefinition = "jsonb")
    private Map<String, Object> displayedInAppNotifications;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "group_titles_auto_generation", columnDefinition = "jsonb")
    private Map<String, Object> groupTitlesAutoGeneration;

    @Column(name = "preferred_language")
    private String preferredLanguage;

    @Column(name = "terms_accepted_at")
    private LocalDateTime termsAcceptedAt;

    // Relationships
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Account> accounts = new ArrayList<>();

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ApiToken> apiTokens = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CollaboratorsOnTypebots> collaborations = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MemberInWorkspace> workspaces = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Session> sessions = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BannedIp> bannedIps = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserCredentials> credentials = new ArrayList<>();

    // Constructors
    public User() {}

    public User(String email, String name) {
        this.email = email;
        this.name = name;
        this.lastActivityAt = LocalDateTime.now();
    }

    // Getters and setters
    public LocalDateTime getLastActivityAt() {
        return lastActivityAt;
    }

    public void setLastActivityAt(LocalDateTime lastActivityAt) {
        this.lastActivityAt = lastActivityAt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getEmailVerified() {
        return emailVerified;
    }

    public void setEmailVerified(LocalDateTime emailVerified) {
        this.emailVerified = emailVerified;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public List<String> getOnboardingCategories() {
        return onboardingCategories;
    }

    public void setOnboardingCategories(List<String> onboardingCategories) {
        this.onboardingCategories = onboardingCategories;
    }

    public String getReferral() {
        return referral;
    }

    public void setReferral(String referral) {
        this.referral = referral;
    }

    public GraphNavigation getGraphNavigation() {
        return graphNavigation;
    }

    public void setGraphNavigation(GraphNavigation graphNavigation) {
        this.graphNavigation = graphNavigation;
    }

    public String getPreferredAppAppearance() {
        return preferredAppAppearance;
    }

    public void setPreferredAppAppearance(String preferredAppAppearance) {
        this.preferredAppAppearance = preferredAppAppearance;
    }

    public Map<String, Object> getDisplayedInAppNotifications() {
        return displayedInAppNotifications;
    }

    public void setDisplayedInAppNotifications(Map<String, Object> displayedInAppNotifications) {
        this.displayedInAppNotifications = displayedInAppNotifications;
    }

    public Map<String, Object> getGroupTitlesAutoGeneration() {
        return groupTitlesAutoGeneration;
    }

    public void setGroupTitlesAutoGeneration(Map<String, Object> groupTitlesAutoGeneration) {
        this.groupTitlesAutoGeneration = groupTitlesAutoGeneration;
    }

    public String getPreferredLanguage() {
        return preferredLanguage;
    }

    public void setPreferredLanguage(String preferredLanguage) {
        this.preferredLanguage = preferredLanguage;
    }

    public LocalDateTime getTermsAcceptedAt() {
        return termsAcceptedAt;
    }

    public void setTermsAcceptedAt(LocalDateTime termsAcceptedAt) {
        this.termsAcceptedAt = termsAcceptedAt;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    public List<ApiToken> getApiTokens() {
        return apiTokens;
    }

    public void setApiTokens(List<ApiToken> apiTokens) {
        this.apiTokens = apiTokens;
    }

    public List<CollaboratorsOnTypebots> getCollaborations() {
        return collaborations;
    }

    public void setCollaborations(List<CollaboratorsOnTypebots> collaborations) {
        this.collaborations = collaborations;
    }

    public List<MemberInWorkspace> getWorkspaces() {
        return workspaces;
    }

    public void setWorkspaces(List<MemberInWorkspace> workspaces) {
        this.workspaces = workspaces;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    public List<BannedIp> getBannedIps() {
        return bannedIps;
    }

    public void setBannedIps(List<BannedIp> bannedIps) {
        this.bannedIps = bannedIps;
    }

    public List<UserCredentials> getCredentials() {
        return credentials;
    }

    public void setCredentials(List<UserCredentials> credentials) {
        this.credentials = credentials;
    }
}