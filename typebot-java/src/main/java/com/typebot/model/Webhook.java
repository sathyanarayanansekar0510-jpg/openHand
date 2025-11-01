package com.typebot.model;
import jakarta.persistence.*;

@Entity @Table(name = "webhooks")
public class Webhook extends BaseEntity {
    @Column(nullable = false) private String url;
    private String method;
    @Column(name = "typebot_id", nullable = false) private String typebotId;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "typebot_id", insertable = false, updatable = false) private Typebot typebot;
    
    public Webhook() {}
    public String getUrl() { return url; } public void setUrl(String url) { this.url = url; }
    public String getMethod() { return method; } public void setMethod(String method) { this.method = method; }
    public String getTypebotId() { return typebotId; } public void setTypebotId(String typebotId) { this.typebotId = typebotId; }
    public Typebot getTypebot() { return typebot; } public void setTypebot(Typebot typebot) { this.typebot = typebot; }
}
