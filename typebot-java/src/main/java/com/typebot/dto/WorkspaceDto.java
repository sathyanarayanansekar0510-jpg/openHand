package com.typebot.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.typebot.model.enums.Plan;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Data Transfer Object for Workspace entity.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkspaceDto {

    private String id;

    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name must not exceed 255 characters")
    private String name;

    private Plan plan;
    private String stripeCustomerId;
    private Integer additionalChatsIndex;
    private Integer additionalStorageIndex;
    private Boolean isQuarantined;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Statistics
    private Long totalTypebots;
    private Long totalMembers;
    private Long totalResults;

    // Members
    private List<MemberDto> members;

    // Constructors
    public WorkspaceDto() {}

    public WorkspaceDto(String id, String name, Plan plan) {
        this.id = id;
        this.name = name;
        this.plan = plan;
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

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    public String getStripeCustomerId() {
        return stripeCustomerId;
    }

    public void setStripeCustomerId(String stripeCustomerId) {
        this.stripeCustomerId = stripeCustomerId;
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

    public Boolean getIsQuarantined() {
        return isQuarantined;
    }

    public void setIsQuarantined(Boolean isQuarantined) {
        this.isQuarantined = isQuarantined;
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

    public Long getTotalTypebots() {
        return totalTypebots;
    }

    public void setTotalTypebots(Long totalTypebots) {
        this.totalTypebots = totalTypebots;
    }

    public Long getTotalMembers() {
        return totalMembers;
    }

    public void setTotalMembers(Long totalMembers) {
        this.totalMembers = totalMembers;
    }

    public Long getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(Long totalResults) {
        this.totalResults = totalResults;
    }

    public List<MemberDto> getMembers() {
        return members;
    }

    public void setMembers(List<MemberDto> members) {
        this.members = members;
    }

    /**
     * DTO for workspace creation requests.
     */
    public static class CreateWorkspaceRequest {
        @NotBlank(message = "Name is required")
        private String name;

        private Plan plan = Plan.FREE;

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public Plan getPlan() { return plan; }
        public void setPlan(Plan plan) { this.plan = plan; }
    }

    /**
     * DTO for workspace update requests.
     */
    public static class UpdateWorkspaceRequest {
        private String name;
        private Plan plan;
        private Boolean isQuarantined;

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public Plan getPlan() { return plan; }
        public void setPlan(Plan plan) { this.plan = plan; }
        public Boolean getIsQuarantined() { return isQuarantined; }
        public void setIsQuarantined(Boolean isQuarantined) { this.isQuarantined = isQuarantined; }
    }

    /**
     * DTO for workspace member information.
     */
    public static class MemberDto {
        private String userId;
        private String userName;
        private String userEmail;
        private String role;
        private LocalDateTime joinedAt;

        // Getters and setters
        public String getUserId() { return userId; }
        public void setUserId(String userId) { this.userId = userId; }
        public String getUserName() { return userName; }
        public void setUserName(String userName) { this.userName = userName; }
        public String getUserEmail() { return userEmail; }
        public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
        public LocalDateTime getJoinedAt() { return joinedAt; }
        public void setJoinedAt(LocalDateTime joinedAt) { this.joinedAt = joinedAt; }
    }

    /**
     * DTO for adding member to workspace.
     */
    public static class AddMemberRequest {
        @NotBlank(message = "Email is required")
        private String email;

        private String role = "MEMBER";

        // Getters and setters
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }
}