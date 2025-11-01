package com.typebot.model;
import jakarta.persistence.*;

@Entity @Table(name = "banned_ips")
public class BannedIp extends BaseEntity {
    private String ip;
    @Column(name = "user_id") private String userId;
    @Column(name = "typebot_id") private String typebotId;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "user_id", insertable = false, updatable = false) private User user;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "typebot_id", insertable = false, updatable = false) private Typebot typebot;
    
    public BannedIp() {}
    public String getIp() { return ip; } public void setIp(String ip) { this.ip = ip; }
    public String getUserId() { return userId; } public void setUserId(String userId) { this.userId = userId; }
    public String getTypebotId() { return typebotId; } public void setTypebotId(String typebotId) { this.typebotId = typebotId; }
    public User getUser() { return user; } public void setUser(User user) { this.user = user; }
    public Typebot getTypebot() { return typebot; } public void setTypebot(Typebot typebot) { this.typebot = typebot; }
}
