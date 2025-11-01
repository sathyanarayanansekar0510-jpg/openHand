package com.typebot.model;

import com.typebot.model.enums.WorkspaceRole;
import jakarta.persistence.*;

@Entity
@Table(name = "member_in_workspace", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "workspace_id"})
})
public class MemberInWorkspace extends BaseEntity {
    @Column(name = "user_id", nullable = false) private String userId;
    @Column(name = "workspace_id", nullable = false) private String workspaceId;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private WorkspaceRole role;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "user_id", insertable = false, updatable = false) private User user;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "workspace_id", insertable = false, updatable = false) private Workspace workspace;
    
    public MemberInWorkspace() {}
    public MemberInWorkspace(String userId, String workspaceId, WorkspaceRole role) {
        this.userId = userId; this.workspaceId = workspaceId; this.role = role;
    }
    
    public String getUserId() { return userId; } public void setUserId(String userId) { this.userId = userId; }
    public String getWorkspaceId() { return workspaceId; } public void setWorkspaceId(String workspaceId) { this.workspaceId = workspaceId; }
    public WorkspaceRole getRole() { return role; } public void setRole(WorkspaceRole role) { this.role = role; }
    public User getUser() { return user; } public void setUser(User user) { this.user = user; }
    public Workspace getWorkspace() { return workspace; } public void setWorkspace(Workspace workspace) { this.workspace = workspace; }
}
