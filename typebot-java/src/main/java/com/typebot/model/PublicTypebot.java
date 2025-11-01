package com.typebot.model;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.util.List;
import java.util.Map;

@Entity @Table(name = "public_typebots")
public class PublicTypebot extends BaseEntity {
    private String version;
    @Column(name = "typebot_id", unique = true, nullable = false) private String typebotId;
    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "jsonb") private List<Map<String, Object>> groups;
    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "jsonb") private List<Map<String, Object>> events;
    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "jsonb") private List<Map<String, Object>> variables;
    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "jsonb") private List<Map<String, Object>> edges;
    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "jsonb") private Map<String, Object> theme;
    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "jsonb") private Map<String, Object> settings;
    @OneToOne(fetch = FetchType.LAZY) @JoinColumn(name = "typebot_id", insertable = false, updatable = false) private Typebot typebot;
    
    public PublicTypebot() {}
    public String getVersion() { return version; } public void setVersion(String version) { this.version = version; }
    public String getTypebotId() { return typebotId; } public void setTypebotId(String typebotId) { this.typebotId = typebotId; }
    public List<Map<String, Object>> getGroups() { return groups; } public void setGroups(List<Map<String, Object>> groups) { this.groups = groups; }
    public List<Map<String, Object>> getEvents() { return events; } public void setEvents(List<Map<String, Object>> events) { this.events = events; }
    public List<Map<String, Object>> getVariables() { return variables; } public void setVariables(List<Map<String, Object>> variables) { this.variables = variables; }
    public List<Map<String, Object>> getEdges() { return edges; } public void setEdges(List<Map<String, Object>> edges) { this.edges = edges; }
    public Map<String, Object> getTheme() { return theme; } public void setTheme(Map<String, Object> theme) { this.theme = theme; }
    public Map<String, Object> getSettings() { return settings; } public void setSettings(Map<String, Object> settings) { this.settings = settings; }
    public Typebot getTypebot() { return typebot; } public void setTypebot(Typebot typebot) { this.typebot = typebot; }
}
