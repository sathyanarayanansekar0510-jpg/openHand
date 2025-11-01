package com.typebot.repository;

import com.typebot.model.Webhook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WebhookRepository extends JpaRepository<Webhook, String> {
    List<Webhook> findByTypebotId(String typebotId);
    List<Webhook> findByUrl(String url);
    List<Webhook> findByMethod(String method);
    List<Webhook> findByTypebotIdAndMethod(String typebotId, String method);
}
