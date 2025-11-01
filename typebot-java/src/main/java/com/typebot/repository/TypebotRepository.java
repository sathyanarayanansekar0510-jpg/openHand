package com.typebot.repository;

import com.typebot.model.Typebot;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Typebot entity operations.
 */
@Repository
public interface TypebotRepository extends JpaRepository<Typebot, String> {

    /**
     * Find typebots by workspace ID.
     */
    List<Typebot> findByWorkspaceId(String workspaceId);

    /**
     * Find typebots by workspace ID with pagination.
     */
    Page<Typebot> findByWorkspaceId(String workspaceId, Pageable pageable);

    /**
     * Find typebot by name and workspace ID.
     */
    Optional<Typebot> findByNameAndWorkspaceId(String name, String workspaceId);

    /**
     * Find published typebots.
     */
    @Query("SELECT t FROM Typebot t WHERE t.isArchived = false AND t.publicId IS NOT NULL")
    List<Typebot> findPublishedTypebots();

    /**
     * Find typebot by public ID.
     */
    @Query("SELECT t FROM Typebot t WHERE t.publicId = :publicId AND t.isArchived = false")
    Optional<Typebot> findByPublicId(@Param("publicId") String publicId);

    /**
     * Find typebots by folder ID.
     */
    List<Typebot> findByFolderId(String folderId);

    /**
     * Find typebots without folder (root level).
     */
    @Query("SELECT t FROM Typebot t WHERE t.folderId IS NULL AND t.workspaceId = :workspaceId")
    List<Typebot> findRootTypebotsByWorkspace(@Param("workspaceId") String workspaceId);

    /**
     * Find archived typebots.
     */
    List<Typebot> findByIsArchivedTrue();

    /**
     * Find active typebots (not archived).
     */
    List<Typebot> findByIsArchivedFalse();

    /**
     * Find typebots by name containing (case insensitive).
     */
    @Query("SELECT t FROM Typebot t WHERE LOWER(t.name) LIKE LOWER(CONCAT('%', :name, '%')) AND t.workspaceId = :workspaceId")
    List<Typebot> findByNameContainingAndWorkspaceId(@Param("name") String name, 
                                                     @Param("workspaceId") String workspaceId);

    /**
     * Find typebots created after a specific date.
     */
    List<Typebot> findByCreatedAtAfter(LocalDateTime date);

    /**
     * Find typebots updated after a specific date.
     */
    List<Typebot> findByUpdatedAtAfter(LocalDateTime date);

    /**
     * Count typebots by workspace.
     */
    long countByWorkspaceId(String workspaceId);

    /**
     * Count published typebots by workspace.
     */
    @Query("SELECT COUNT(t) FROM Typebot t WHERE t.workspaceId = :workspaceId AND t.publicId IS NOT NULL AND t.isArchived = false")
    long countPublishedTypebotsByWorkspace(@Param("workspaceId") String workspaceId);

    /**
     * Find typebots with custom domain.
     */
    @Query("SELECT t FROM Typebot t WHERE t.customDomain IS NOT NULL")
    List<Typebot> findTypebotsWithCustomDomain();

    /**
     * Find typebots by icon.
     */
    List<Typebot> findByIcon(String icon);

    /**
     * Find typebots with results.
     */
    @Query("SELECT DISTINCT t FROM Typebot t JOIN t.results r WHERE r.isCompleted = true")
    List<Typebot> findTypebotsWithCompletedResults();

    /**
     * Find typebots by multiple criteria.
     */
    @Query("SELECT t FROM Typebot t WHERE " +
           "t.workspaceId = :workspaceId AND " +
           "(:name IS NULL OR LOWER(t.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:isArchived IS NULL OR t.isArchived = :isArchived) AND " +
           "(:folderId IS NULL OR t.folderId = :folderId) AND " +
           "(:isPublished IS NULL OR " +
           "  (:isPublished = true AND t.publicId IS NOT NULL) OR " +
           "  (:isPublished = false AND t.publicId IS NULL))")
    Page<Typebot> findByMultipleCriteria(@Param("workspaceId") String workspaceId,
                                        @Param("name") String name,
                                        @Param("isArchived") Boolean isArchived,
                                        @Param("folderId") String folderId,
                                        @Param("isPublished") Boolean isPublished,
                                        Pageable pageable);

    /**
     * Get typebot statistics by workspace.
     */
    @Query("SELECT " +
           "COUNT(t) as total, " +
           "SUM(CASE WHEN t.publicId IS NOT NULL THEN 1 ELSE 0 END) as published, " +
           "SUM(CASE WHEN t.isArchived = true THEN 1 ELSE 0 END) as archived " +
           "FROM Typebot t WHERE t.workspaceId = :workspaceId")
    Object[] getTypebotStatsByWorkspace(@Param("workspaceId") String workspaceId);
}