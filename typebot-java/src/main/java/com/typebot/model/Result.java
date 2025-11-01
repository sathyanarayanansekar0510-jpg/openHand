package com.typebot.model;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.util.Map;

@Entity @Table(name = "results", indexes = {
    @Index(name = "idx_result_typebot_started_created", columnList = "typebot_id, has_started, created_at"),
    @Index(name = "idx_result_typebot_completed", columnList = "typebot_id, is_completed")
})
public class Result extends BaseEntity {
    @Column(name = "typebot_id", nullable = false) private String typebotId;
    @JdbcTypeCode(SqlTypes.JSON) @Column(columnDefinition = "jsonb") private Map<String, Object> variables;
    @Column(name = "is_completed", nullable = false) private Boolean isCompleted;
    @Column(name = "has_started") private Boolean hasStarted;
    @Column(name = "is_archived") private Boolean isArchived = false;
    @Column(name = "last_chat_session_id") private String lastChatSessionId;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "typebot_id", insertable = false, updatable = false) private Typebot typebot;
    
    public Result() {}
    public String getTypebotId() { return typebotId; } public void setTypebotId(String typebotId) { this.typebotId = typebotId; }
    public Map<String, Object> getVariables() { return variables; } public void setVariables(Map<String, Object> variables) { this.variables = variables; }
    public Boolean getIsCompleted() { return isCompleted; } public void setIsCompleted(Boolean isCompleted) { this.isCompleted = isCompleted; }
    public Boolean getHasStarted() { return hasStarted; } public void setHasStarted(Boolean hasStarted) { this.hasStarted = hasStarted; }
    public Boolean getIsArchived() { return isArchived; } public void setIsArchived(Boolean isArchived) { this.isArchived = isArchived; }
    public String getLastChatSessionId() { return lastChatSessionId; } public void setLastChatSessionId(String lastChatSessionId) { this.lastChatSessionId = lastChatSessionId; }
    public Typebot getTypebot() { return typebot; } public void setTypebot(Typebot typebot) { this.typebot = typebot; }
}
