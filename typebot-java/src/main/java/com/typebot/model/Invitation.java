package com.typebot.model;
import com.typebot.model.enums.CollaborationType;
import jakarta.persistence.*;

@Entity @Table(name = "invitations", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"email", "typebot_id"})
})
public class Invitation extends BaseEntity {
    @Column(nullable = false) private String email;
    @Column(name = "typebot_id", nullable = false) private String typebotId;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private CollaborationType type;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "typebot_id", insertable = false, updatable = false) private Typebot typebot;
    
    public Invitation() {}
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public String getTypebotId() { return typebotId; } public void setTypebotId(String typebotId) { this.typebotId = typebotId; }
    public CollaborationType getType() { return type; } public void setType(CollaborationType type) { this.type = type; }
    public Typebot getTypebot() { return typebot; } public void setTypebot(Typebot typebot) { this.typebot = typebot; }
}
