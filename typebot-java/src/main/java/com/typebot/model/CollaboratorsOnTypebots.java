package com.typebot.model;

import com.typebot.model.enums.CollaborationType;
import jakarta.persistence.*;

/**
 * Entity representing collaborators on typebots.
 */
@Entity
@Table(name = "collaborators_on_typebots", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "typebot_id"})
})
public class CollaboratorsOnTypebots extends BaseEntity {

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "typebot_id", nullable = false)
    private String typebotId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CollaborationType type;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "typebot_id", insertable = false, updatable = false)
    private Typebot typebot;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;

    // Constructors
    public CollaboratorsOnTypebots() {}

    public CollaboratorsOnTypebots(String userId, String typebotId, CollaborationType type) {
        this.userId = userId;
        this.typebotId = typebotId;
        this.type = type;
    }

    // Getters and setters
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getTypebotId() {
        return typebotId;
    }

    public void setTypebotId(String typebotId) {
        this.typebotId = typebotId;
    }

    public CollaborationType getType() {
        return type;
    }

    public void setType(CollaborationType type) {
        this.type = type;
    }

    public Typebot getTypebot() {
        return typebot;
    }

    public void setTypebot(Typebot typebot) {
        this.typebot = typebot;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}