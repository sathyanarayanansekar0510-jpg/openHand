package com.typebot.service;

import com.typebot.dto.UserDto;
import com.typebot.model.User;
import com.typebot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service class for User entity operations.
 */
@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Create a new user.
     */
    public UserDto createUser(UserDto.CreateUserRequest request) {
        // Check if user already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("User with email " + request.getEmail() + " already exists");
        }

        User user = new User();
        user.setId(UUID.randomUUID().toString());
        user.setName(request.getName());
        user.setEmail(request.getEmail().toLowerCase());
        user.setCompany(request.getCompany());
        user.setOnboardingCategories(request.getOnboardingCategories());
        user.setReferral(request.getReferral());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);
        return convertToDto(savedUser);
    }

    /**
     * Get user by ID.
     */
    @Transactional(readOnly = true)
    public Optional<UserDto> getUserById(String id) {
        return userRepository.findById(id).map(this::convertToDto);
    }

    /**
     * Get user by email.
     */
    @Transactional(readOnly = true)
    public Optional<UserDto> getUserByEmail(String email) {
        return userRepository.findByEmailIgnoreCase(email).map(this::convertToDto);
    }

    /**
     * Update user.
     */
    public UserDto updateUser(String id, UserDto.UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));

        if (request.getName() != null) {
            user.setName(request.getName());
        }
        if (request.getCompany() != null) {
            user.setCompany(request.getCompany());
        }
        if (request.getOnboardingCategories() != null) {
            user.setOnboardingCategories(request.getOnboardingCategories());
        }

        user.setUpdatedAt(LocalDateTime.now());
        User savedUser = userRepository.save(user);
        return convertToDto(savedUser);
    }

    /**
     * Delete user.
     */
    public void deleteUser(String id) {
        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    /**
     * Get all users with pagination.
     */
    @Transactional(readOnly = true)
    public Page<UserDto> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map(this::convertToDto);
    }

    /**
     * Search users by multiple criteria.
     */
    @Transactional(readOnly = true)
    public Page<UserDto> searchUsers(String email, String name, String company, Pageable pageable) {
        return userRepository.findByMultipleCriteria(email, name, company, pageable)
                .map(this::convertToDto);
    }

    /**
     * Get users by name containing.
     */
    @Transactional(readOnly = true)
    public List<UserDto> getUsersByNameContaining(String name) {
        return userRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Verify user email.
     */
    public UserDto verifyUserEmail(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));

        user.setEmailVerified(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        User savedUser = userRepository.save(user);
        return convertToDto(savedUser);
    }

    /**
     * Get user statistics.
     */
    @Transactional(readOnly = true)
    public UserStatistics getUserStatistics() {
        long totalUsers = userRepository.countTotalUsers();
        long verifiedUsers = userRepository.countVerifiedUsers();
        return new UserStatistics(totalUsers, verifiedUsers);
    }

    /**
     * Get recent users.
     */
    @Transactional(readOnly = true)
    public List<UserDto> getRecentUsers(int days) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(days);
        return userRepository.findByCreatedAtAfter(cutoffDate)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Check if user exists by email.
     */
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    /**
     * Convert User entity to DTO.
     */
    private UserDto convertToDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setEmailVerified(user.getEmailVerified());
        dto.setImage(user.getImage());
        dto.setCompany(user.getCompany());
        dto.setOnboardingCategories(user.getOnboardingCategories());
        dto.setReferral(user.getReferral());
        dto.setCreatedAt(user.getCreatedAt());
        dto.setUpdatedAt(user.getUpdatedAt());
        return dto;
    }

    /**
     * User statistics DTO.
     */
    public static class UserStatistics {
        private final long totalUsers;
        private final long verifiedUsers;

        public UserStatistics(long totalUsers, long verifiedUsers) {
            this.totalUsers = totalUsers;
            this.verifiedUsers = verifiedUsers;
        }

        public long getTotalUsers() { return totalUsers; }
        public long getVerifiedUsers() { return verifiedUsers; }
        public long getUnverifiedUsers() { return totalUsers - verifiedUsers; }
        public double getVerificationRate() { 
            return totalUsers > 0 ? (double) verifiedUsers / totalUsers * 100 : 0; 
        }
    }
}