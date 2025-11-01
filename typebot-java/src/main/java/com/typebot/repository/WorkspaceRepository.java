package com.typebot.repository;

import com.typebot.model.Workspace;
import com.typebot.model.enums.Plan;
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
 * Repository interface for Workspace entity operations.
 */
@Repository
public interface WorkspaceRepository extends JpaRepository<Workspace, String> {

    /**
     * Find workspace by name.
     */
    Optional<Workspace> findByName(String name);

    /**
     * Find workspaces by plan.
     */
    List<Workspace> findByPlan(Plan plan);

    /**
     * Find workspaces by stripe customer ID.
     */
    Optional<Workspace> findByStripeCustomerId(String stripeCustomerId);

    /**
     * Find workspaces created after a specific date.
     */
    List<Workspace> findByCreatedAtAfter(LocalDateTime date);

    /**
     * Find workspaces with custom domain.
     */
    @Query("SELECT w FROM Workspace w WHERE w.customDomains IS NOT EMPTY")
    List<Workspace> findWorkspacesWithCustomDomains();

    /**
     * Find workspaces by plan and creation date.
     */
    @Query("SELECT w FROM Workspace w WHERE w.plan = :plan AND w.createdAt >= :startDate")
    List<Workspace> findByPlanAndCreatedAtAfter(@Param("plan") Plan plan, 
                                               @Param("startDate") LocalDateTime startDate);

    /**
     * Count workspaces by plan.
     */
    @Query("SELECT COUNT(w) FROM Workspace w WHERE w.plan = :plan")
    long countByPlan(@Param("plan") Plan plan);

    /**
     * Find workspaces with billing enabled.
     */
    @Query("SELECT w FROM Workspace w WHERE w.stripeCustomerId IS NOT NULL")
    List<Workspace> findWorkspacesWithBilling();

    /**
     * Find workspaces by name containing (case insensitive).
     */
    @Query("SELECT w FROM Workspace w WHERE LOWER(w.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Workspace> findByNameContainingIgnoreCase(@Param("name") String name);

    /**
     * Find workspaces with additional chats purchased.
     */
    @Query("SELECT w FROM Workspace w WHERE w.additionalChatsIndex > 0")
    List<Workspace> findWorkspacesWithAdditionalChats();

    /**
     * Find workspaces with additional storage purchased.
     */
    @Query("SELECT w FROM Workspace w WHERE w.additionalStorageIndex > 0")
    List<Workspace> findWorkspacesWithAdditionalStorage();

    /**
     * Find workspaces by multiple criteria with pagination.
     */
    @Query("SELECT w FROM Workspace w WHERE " +
           "(:name IS NULL OR LOWER(w.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:plan IS NULL OR w.plan = :plan) AND " +
           "(:hasStripeCustomer IS NULL OR " +
           "  (:hasStripeCustomer = true AND w.stripeCustomerId IS NOT NULL) OR " +
           "  (:hasStripeCustomer = false AND w.stripeCustomerId IS NULL))")
    Page<Workspace> findByMultipleCriteria(@Param("name") String name,
                                          @Param("plan") Plan plan,
                                          @Param("hasStripeCustomer") Boolean hasStripeCustomer,
                                          Pageable pageable);

    /**
     * Find workspaces with expired trials.
     */
    @Query("SELECT w FROM Workspace w WHERE w.plan = 'FREE' AND w.createdAt < :cutoffDate")
    List<Workspace> findExpiredTrialWorkspaces(@Param("cutoffDate") LocalDateTime cutoffDate);

    /**
     * Get workspace statistics.
     */
    @Query("SELECT w.plan, COUNT(w) FROM Workspace w GROUP BY w.plan")
    List<Object[]> getWorkspaceStatsByPlan();
}