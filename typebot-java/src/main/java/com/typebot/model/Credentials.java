package com.typebot.model;
import jakarta.persistence.*;

@Entity @Table(name = "credentials")
public class Credentials extends BaseEntity {
    @Column(name = "workspace_id", nullable = false) private String workspaceId;
    private String data;
    private String name;
    private String type;
    private String iv;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "workspace_id", insertable = false, updatable = false) private Workspace workspace;
    
    public Credentials() {}
    public String getWorkspaceId() { return workspaceId; } public void setWorkspaceId(String workspaceId) { this.workspaceId = workspaceId; }
    public String getData() { return data; } public void setData(String data) { this.data = data; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getType() { return type; } public void setType(String type) { this.type = type; }
    public String getIv() { return iv; } public void setIv(String iv) { this.iv = iv; }
    public Workspace getWorkspace() { return workspace; } public void setWorkspace(Workspace workspace) { this.workspace = workspace; }
}
