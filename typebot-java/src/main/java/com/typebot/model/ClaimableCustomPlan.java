package com.typebot.model;
import jakarta.persistence.*;

@Entity @Table(name = "claimable_custom_plans")
public class ClaimableCustomPlan extends BaseEntity {
    @Column(name = "workspace_id", unique = true, nullable = false) private String workspaceId;
    @OneToOne(fetch = FetchType.LAZY) @JoinColumn(name = "workspace_id", insertable = false, updatable = false) private Workspace workspace;
    
    public ClaimableCustomPlan() {}
    public String getWorkspaceId() { return workspaceId; } public void setWorkspaceId(String workspaceId) { this.workspaceId = workspaceId; }
    public Workspace getWorkspace() { return workspace; } public void setWorkspace(Workspace workspace) { this.workspace = workspace; }
}
