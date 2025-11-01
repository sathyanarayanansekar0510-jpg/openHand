package com.typebot.repository;

import com.typebot.model.Result;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ResultRepository extends JpaRepository<Result, String> {
    List<Result> findByTypebotId(String typebotId);
    Page<Result> findByTypebotId(String typebotId, Pageable pageable);
    List<Result> findByIsCompleted(Boolean isCompleted);
    List<Result> findByTypebotIdAndIsCompleted(String typebotId, Boolean isCompleted);
    List<Result> findByHasStarted(Boolean hasStarted);
    List<Result> findByIsArchived(Boolean isArchived);
    List<Result> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
    
    @Query("SELECT COUNT(r) FROM Result r WHERE r.typebotId = :typebotId AND r.isCompleted = true")
    long countCompletedByTypebot(@Param("typebotId") String typebotId);
    
    @Query("SELECT COUNT(r) FROM Result r WHERE r.typebotId = :typebotId AND r.hasStarted = true")
    long countStartedByTypebot(@Param("typebotId") String typebotId);
    
    @Query("SELECT r FROM Result r WHERE r.typebotId = :typebotId AND r.createdAt >= :startDate AND r.isArchived = false")
    List<Result> findRecentResultsByTypebot(@Param("typebotId") String typebotId, @Param("startDate") LocalDateTime startDate);
}
