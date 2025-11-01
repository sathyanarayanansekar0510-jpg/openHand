package com.typebot.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Data Transfer Object for User entity.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDto {

    private String id;

    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name must not exceed 255 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    private LocalDateTime emailVerified;
    private String image;
    private String company;
    private List<String> onboardingCategories;
    private String referral;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructors
    public UserDto() {}

    public UserDto(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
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

    /**
     * DTO for user creation requests.
     */
    public static class CreateUserRequest {
        @NotBlank(message = "Name is required")
        private String name;

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        private String email;

        private String company;
        private List<String> onboardingCategories;
        private String referral;

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getCompany() { return company; }
        public void setCompany(String company) { this.company = company; }
        public List<String> getOnboardingCategories() { return onboardingCategories; }
        public void setOnboardingCategories(List<String> onboardingCategories) { this.onboardingCategories = onboardingCategories; }
        public String getReferral() { return referral; }
        public void setReferral(String referral) { this.referral = referral; }
    }

    /**
     * DTO for user update requests.
     */
    public static class UpdateUserRequest {
        private String name;
        private String company;
        private List<String> onboardingCategories;

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getCompany() { return company; }
        public void setCompany(String company) { this.company = company; }
        public List<String> getOnboardingCategories() { return onboardingCategories; }
        public void setOnboardingCategories(List<String> onboardingCategories) { this.onboardingCategories = onboardingCategories; }
    }
}