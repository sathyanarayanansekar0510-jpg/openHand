package com.typebot.model;
import jakarta.persistence.*;
import java.util.List;

@Entity @Table(name = "dashboard_folders")
public class DashboardFolder extends BaseEntity {
    @Column(nullable = false) private String name;
    @Column(name = "parent_folder_id") private String parentFolderId;
    @Column(name = "workspace_id", nullable = false) private String workspaceId;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "parent_folder_id", insertable = false, updatable = false) private DashboardFolder parentFolder;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "workspace_id", insertable = false, updatable = false) private Workspace workspace;
    @OneToMany(mappedBy = "parentFolder") private List<DashboardFolder> childrenFolder;
    @OneToMany(mappedBy = "folder") private List<Typebot> typebots;
    
    public DashboardFolder() {}
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getParentFolderId() { return parentFolderId; } public void setParentFolderId(String parentFolderId) { this.parentFolderId = parentFolderId; }
    public String getWorkspaceId() { return workspaceId; } public void setWorkspaceId(String workspaceId) { this.workspaceId = workspaceId; }
    public DashboardFolder getParentFolder() { return parentFolder; } public void setParentFolder(DashboardFolder parentFolder) { this.parentFolder = parentFolder; }
    public Workspace getWorkspace() { return workspace; } public void setWorkspace(Workspace workspace) { this.workspace = workspace; }
    public List<DashboardFolder> getChildrenFolder() { return childrenFolder; } public void setChildrenFolder(List<DashboardFolder> childrenFolder) { this.childrenFolder = childrenFolder; }
    public List<Typebot> getTypebots() { return typebots; } public void setTypebots(List<Typebot> typebots) { this.typebots = typebots; }
}
