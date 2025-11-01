package com.typebot.model;
import jakarta.persistence.*;

@Entity @Table(name = "user_credentials")
public class UserCredentials extends BaseEntity {
    @Column(name = "user_id", nullable = false) private String userId;
    @Column(columnDefinition = "TEXT") private String data;
    private String name;
    private String type;
    private String iv;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "user_id", insertable = false, updatable = false) private User user;
    
    public UserCredentials() {}
    public String getUserId() { return userId; } public void setUserId(String userId) { this.userId = userId; }
    public String getData() { return data; } public void setData(String data) { this.data = data; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getType() { return type; } public void setType(String type) { this.type = type; }
    public String getIv() { return iv; } public void setIv(String iv) { this.iv = iv; }
    public User getUser() { return user; } public void setUser(User user) { this.user = user; }
}
