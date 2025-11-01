package com.typebot.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Session entity for user sessions.
 */
@Entity
@Table(name = "sessions")
public class Session extends BaseEntity {

    @Column(name = "session_token", unique = true, nullable = false)
    private String sessionToken;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(nullable = false)
    private LocalDateTime expires;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;

    // Constructors
    public Session() {}

    public Session(String sessionToken, String userId, LocalDateTime expires) {
        this.sessionToken = sessionToken;
        this.userId = userId;
        this.expires = expires;
    }

    // Getters and setters
    public String getSessionToken() {
        return sessionToken;
    }

    public void setSessionToken(String sessionToken) {
        this.sessionToken = sessionToken;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public LocalDateTime getExpires() {
        return expires;
    }

    public void setExpires(LocalDateTime expires) {
        this.expires = expires;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}