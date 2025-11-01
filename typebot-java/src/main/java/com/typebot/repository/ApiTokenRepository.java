package com.typebot.repository;

import com.typebot.model.ApiToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApiTokenRepository extends JpaRepository<ApiToken, String> {
    List<ApiToken> findByOwnerId(String ownerId);
    Optional<ApiToken> findByToken(String token);
    Optional<ApiToken> findByNameAndOwnerId(String name, String ownerId);
    boolean existsByToken(String token);
    long countByOwnerId(String ownerId);
}
