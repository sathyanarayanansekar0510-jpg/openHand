package com.typebot.model;

import jakarta.persistence.*;

/**
 * API Token entity for user API tokens.
 */
@Entity
@Table(name = "api_tokens")
public class ApiToken extends BaseEntity {

    @Column(nullable = false)
    private String token;

    @Column(nullable = false)
    private String name;

    @Column(name = "owner_id", nullable = false)
    private String ownerId;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", insertable = false, updatable = false)
    private User owner;

    // Constructors
    public ApiToken() {}

    public ApiToken(String token, String name, String ownerId) {
        this.token = token;
        this.name = name;
        this.ownerId = ownerId;
    }

    // Getters and setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }
}