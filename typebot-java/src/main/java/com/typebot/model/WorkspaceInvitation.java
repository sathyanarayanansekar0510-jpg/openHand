package com.typebot.model;
import com.typebot.model.enums.WorkspaceRole;
import jakarta.persistence.*;

@Entity @Table(name = "workspace_invitations", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"email", "workspace_id"})
})
public class WorkspaceInvitation extends BaseEntity {
    @Column(nullable = false) private String email;
    @Column(name = "workspace_id", nullable = false) private String workspaceId;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private WorkspaceRole type;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "workspace_id", insertable = false, updatable = false) private Workspace workspace;
    
    public WorkspaceInvitation() {}
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public String getWorkspaceId() { return workspaceId; } public void setWorkspaceId(String workspaceId) { this.workspaceId = workspaceId; }
    public WorkspaceRole getType() { return type; } public void setType(WorkspaceRole type) { this.type = type; }
    public Workspace getWorkspace() { return workspace; } public void setWorkspace(Workspace workspace) { this.workspace = workspace; }
}
