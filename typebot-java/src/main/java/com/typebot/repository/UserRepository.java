package com.typebot.repository;

import com.typebot.model.User;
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
 * Repository interface for User entity operations.
 */
@Repository
public interface UserRepository extends JpaRepository<User, String> {

    /**
     * Find user by email address.
     */
    Optional<User> findByEmail(String email);

    /**
     * Find user by email address (case insensitive).
     */
    @Query("SELECT u FROM User u WHERE LOWER(u.email) = LOWER(:email)")
    Optional<User> findByEmailIgnoreCase(@Param("email") String email);

    /**
     * Check if user exists by email.
     */
    boolean existsByEmail(String email);

    /**
     * Find users by name containing (case insensitive).
     */
    @Query("SELECT u FROM User u WHERE LOWER(u.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<User> findByNameContainingIgnoreCase(@Param("name") String name);

    /**
     * Find users created after a specific date.
     */
    List<User> findByCreatedAtAfter(LocalDateTime date);

    /**
     * Find users with email verification status.
     */
    List<User> findByEmailVerified(LocalDateTime emailVerified);

    /**
     * Find unverified users (emailVerified is null).
     */
    @Query("SELECT u FROM User u WHERE u.emailVerified IS NULL")
    List<User> findUnverifiedUsers();

    /**
     * Find users by company name.
     */
    List<User> findByCompany(String company);

    /**
     * Find users with onboarding completed.
     */
    List<User> findByOnboardingCategoriesIsNotNull();

    /**
     * Find users by referral source.
     */
    List<User> findByReferral(String referral);

    /**
     * Count total users.
     */
    @Query("SELECT COUNT(u) FROM User u")
    long countTotalUsers();

    /**
     * Count verified users.
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.emailVerified IS NOT NULL")
    long countVerifiedUsers();

    /**
     * Find users with pagination.
     */
    Page<User> findAll(Pageable pageable);

    /**
     * Find users by creation date range.
     */
    @Query("SELECT u FROM User u WHERE u.createdAt BETWEEN :startDate AND :endDate")
    List<User> findByCreatedAtBetween(@Param("startDate") LocalDateTime startDate, 
                                     @Param("endDate") LocalDateTime endDate);

    /**
     * Find users by multiple criteria.
     */
    @Query("SELECT u FROM User u WHERE " +
           "(:email IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%', :email, '%'))) AND " +
           "(:name IS NULL OR LOWER(u.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:company IS NULL OR LOWER(u.company) LIKE LOWER(CONCAT('%', :company, '%')))")
    Page<User> findByMultipleCriteria(@Param("email") String email,
                                     @Param("name") String name,
                                     @Param("company") String company,
                                     Pageable pageable);
}