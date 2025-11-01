package com.typebot.repository;

import com.typebot.model.Credentials;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CredentialsRepository extends JpaRepository<Credentials, String> {
    List<Credentials> findByWorkspaceId(String workspaceId);
    List<Credentials> findByType(String type);
    List<Credentials> findByWorkspaceIdAndType(String workspaceId, String type);
    Optional<Credentials> findByWorkspaceIdAndName(String workspaceId, String name);
}
