package com.typebot.security;

import com.typebot.model.User;
import com.typebot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Custom UserDetailsService implementation for Spring Security.
 */
@Service
@Transactional(readOnly = true)
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        return UserPrincipal.create(user);
    }

    /**
     * Load user by ID (useful for JWT token validation).
     */
    public UserDetails loadUserById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with id: " + id));

        return UserPrincipal.create(user);
    }

    /**
     * Custom UserDetails implementation.
     */
    public static class UserPrincipal implements UserDetails {
        private String id;
        private String email;
        private String name;
        private String password;
        private boolean emailVerified;
        private Collection<? extends GrantedAuthority> authorities;

        public UserPrincipal(String id, String email, String name, String password, 
                            boolean emailVerified, Collection<? extends GrantedAuthority> authorities) {
            this.id = id;
            this.email = email;
            this.name = name;
            this.password = password;
            this.emailVerified = emailVerified;
            this.authorities = authorities;
        }

        public static UserPrincipal create(User user) {
            List<GrantedAuthority> authorities = new ArrayList<>();
            authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
            
            // Add additional roles based on user properties if needed
            if (user.getEmailVerified() != null) {
                authorities.add(new SimpleGrantedAuthority("ROLE_VERIFIED_USER"));
            }

            return new UserPrincipal(
                    user.getId(),
                    user.getEmail(),
                    user.getName(),
                    null, // Password not stored in User entity for OAuth users
                    user.getEmailVerified() != null,
                    authorities
            );
        }

        // UserDetails interface methods
        @Override
        public Collection<? extends GrantedAuthority> getAuthorities() {
            return authorities;
        }

        @Override
        public String getPassword() {
            return password;
        }

        @Override
        public String getUsername() {
            return email;
        }

        @Override
        public boolean isAccountNonExpired() {
            return true;
        }

        @Override
        public boolean isAccountNonLocked() {
            return true;
        }

        @Override
        public boolean isCredentialsNonExpired() {
            return true;
        }

        @Override
        public boolean isEnabled() {
            return true; // Could be based on user status if needed
        }

        // Custom getters
        public String getId() {
            return id;
        }

        public String getEmail() {
            return email;
        }

        public String getName() {
            return name;
        }

        public boolean isEmailVerified() {
            return emailVerified;
        }
    }
}