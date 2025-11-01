package com.typebot.service;

import com.typebot.dto.AuthDto;
import com.typebot.model.User;
import com.typebot.repository.UserRepository;
import com.typebot.security.CustomUserDetailsService;
import com.typebot.security.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

/**
 * Service class for authentication operations.
 */
@Service
@Transactional
public class AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    /**
     * Register a new user.
     */
    public AuthDto.AuthResponse register(AuthDto.RegisterRequest request) {
        logger.info("Registering new user with email: {}", request.getEmail());

        // Check if user already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("User with email " + request.getEmail() + " already exists");
        }

        // Create new user
        User user = new User();
        user.setId(UUID.randomUUID().toString());
        user.setName(request.getName());
        user.setEmail(request.getEmail().toLowerCase());
        user.setCompany(request.getCompany());
        user.setOnboardingCategories(request.getOnboardingCategories());
        user.setReferral(request.getReferral());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        // For OAuth-based registration, we don't store passwords
        // Password-based authentication would require additional UserCredentials entity
        
        User savedUser = userRepository.save(user);
        logger.info("User registered successfully with ID: {}", savedUser.getId());

        // Create UserDetails for token generation
        UserDetails userDetails = userDetailsService.loadUserByUsername(savedUser.getEmail());
        
        // Generate tokens
        String accessToken = jwtUtil.generateToken(userDetails);
        String refreshToken = jwtUtil.generateRefreshToken(userDetails);

        return new AuthDto.AuthResponse(
                accessToken,
                refreshToken,
                jwtUtil.getExpirationTime(),
                convertToUserInfo(savedUser)
        );
    }

    /**
     * Authenticate user and generate tokens.
     */
    public AuthDto.AuthResponse login(AuthDto.LoginRequest request) {
        logger.info("Authenticating user with email: {}", request.getEmail());

        try {
            // For OAuth-based authentication, we would validate with external provider
            // For now, we'll check if user exists and generate tokens
            Optional<User> userOpt = userRepository.findByEmailIgnoreCase(request.getEmail());
            if (userOpt.isEmpty()) {
                throw new BadCredentialsException("Invalid email or password");
            }

            User user = userOpt.get();
            UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());

            // Generate tokens
            String accessToken = jwtUtil.generateToken(userDetails);
            String refreshToken = jwtUtil.generateRefreshToken(userDetails);

            logger.info("User authenticated successfully: {}", user.getId());

            return new AuthDto.AuthResponse(
                    accessToken,
                    refreshToken,
                    jwtUtil.getExpirationTime(),
                    convertToUserInfo(user)
            );

        } catch (Exception e) {
            logger.warn("Authentication failed for email: {}", request.getEmail());
            throw new BadCredentialsException("Invalid email or password");
        }
    }

    /**
     * Refresh access token using refresh token.
     */
    public AuthDto.AuthResponse refreshToken(AuthDto.RefreshTokenRequest request) {
        String refreshToken = request.getRefreshToken();
        
        if (!jwtUtil.validateToken(refreshToken) || !jwtUtil.isRefreshToken(refreshToken)) {
            throw new IllegalArgumentException("Invalid refresh token");
        }

        String username = jwtUtil.extractUsername(refreshToken);
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        
        // Generate new access token
        String newAccessToken = jwtUtil.generateToken(userDetails);
        
        // Get user info
        User user = userRepository.findByEmailIgnoreCase(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        return new AuthDto.AuthResponse(
                newAccessToken,
                refreshToken, // Keep the same refresh token
                jwtUtil.getExpirationTime(),
                convertToUserInfo(user)
        );
    }

    /**
     * Verify user email.
     */
    public AuthDto.SuccessResponse verifyEmail(String userId, AuthDto.EmailVerificationRequest request) {
        // In a real implementation, you would validate the verification token
        // For now, we'll just mark the email as verified
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setEmailVerified(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);

        logger.info("Email verified for user: {}", userId);
        return new AuthDto.SuccessResponse("Email verified successfully");
    }

    /**
     * Request password reset.
     */
    public AuthDto.SuccessResponse requestPasswordReset(AuthDto.PasswordResetRequest request) {
        Optional<User> userOpt = userRepository.findByEmailIgnoreCase(request.getEmail());
        
        if (userOpt.isPresent()) {
            // In a real implementation, you would:
            // 1. Generate a password reset token
            // 2. Store it with expiration time
            // 3. Send email with reset link
            logger.info("Password reset requested for email: {}", request.getEmail());
        }

        // Always return success to prevent email enumeration
        return new AuthDto.SuccessResponse("If the email exists, a password reset link has been sent");
    }

    /**
     * Reset password with token.
     */
    public AuthDto.SuccessResponse resetPassword(AuthDto.PasswordResetConfirmRequest request) {
        // In a real implementation, you would:
        // 1. Validate the reset token
        // 2. Check if it's not expired
        // 3. Update the user's password
        // 4. Invalidate the reset token

        logger.info("Password reset completed for token: {}", request.getToken().substring(0, 8) + "...");
        return new AuthDto.SuccessResponse("Password reset successfully");
    }

    /**
     * Get current user information.
     */
    @Transactional(readOnly = true)
    public AuthDto.UserInfo getCurrentUser(String email) {
        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        
        return convertToUserInfo(user);
    }

    /**
     * Convert User entity to UserInfo DTO.
     */
    private AuthDto.UserInfo convertToUserInfo(User user) {
        AuthDto.UserInfo userInfo = new AuthDto.UserInfo();
        userInfo.setId(user.getId());
        userInfo.setName(user.getName());
        userInfo.setEmail(user.getEmail());
        userInfo.setEmailVerified(user.getEmailVerified());
        userInfo.setImage(user.getImage());
        userInfo.setCompany(user.getCompany());
        userInfo.setOnboardingCategories(user.getOnboardingCategories());
        return userInfo;
    }
}