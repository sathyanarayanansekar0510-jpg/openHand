package com.typebot.model;
import jakarta.persistence.*;

@Entity @Table(name = "custom_domains")
public class CustomDomain extends BaseEntity {
    @Column(unique = true, nullable = false) private String name;
    @Column(name = "workspace_id", nullable = false) private String workspaceId;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "workspace_id", insertable = false, updatable = false) private Workspace workspace;
    
    public CustomDomain() {}
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getWorkspaceId() { return workspaceId; } public void setWorkspaceId(String workspaceId) { this.workspaceId = workspaceId; }
    public Workspace getWorkspace() { return workspace; } public void setWorkspace(Workspace workspace) { this.workspace = workspace; }
}
