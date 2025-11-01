package com.typebot.model;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.util.Map;

@Entity @Table(name = "theme_templates")
public class ThemeTemplate extends BaseEntity {
    @Column(nullable = false) private String name;
    @Column(name = "workspace_id", nullable = false) private String workspaceId;
    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "jsonb") private Map<String, Object> theme;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "workspace_id", insertable = false, updatable = false) private Workspace workspace;
    
    public ThemeTemplate() {}
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getWorkspaceId() { return workspaceId; } public void setWorkspaceId(String workspaceId) { this.workspaceId = workspaceId; }
    public Map<String, Object> getTheme() { return theme; } public void setTheme(Map<String, Object> theme) { this.theme = theme; }
    public Workspace getWorkspace() { return workspace; } public void setWorkspace(Workspace workspace) { this.workspace = workspace; }
}
