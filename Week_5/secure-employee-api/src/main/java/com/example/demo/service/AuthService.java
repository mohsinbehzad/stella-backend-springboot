package com.example.demo.service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.SignupRequest;
import com.example.demo.exception.DuplicateUserException;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Implements exactly the two flows from your notes:
 *
 *   POST /auth/signup
 *        v
 *   AuthController -> AuthService -> Validate Data -> BCrypt Hash
 *        -> UserRepository -> MongoDB
 *
 *   POST /auth/login
 *        v
 *   AuthController -> AuthService -> AuthenticationManager checks
 *        credentials -> JwtService generates token -> LoginResponse
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public void signup(SignupRequest request) {
        log.info("Signup attempt for username={}", request.getUsername());

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateUserException("Username already taken: " + request.getUsername());
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateUserException("Email already registered: " + request.getEmail());
        }

        // Default to USER unless the request explicitly asks for ADMIN.
        // (In a real production app you'd NEVER let a client
        // self-assign ADMIN like this - it's simplified here purely
        // so you can create a test admin account for your demo.)
        Role role = "ADMIN".equalsIgnoreCase(request.getRole()) ? Role.ADMIN : Role.USER;

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                // BCRYPT HASH - never store the plain-text password.
                // encode() is one-way; there's no way to reverse it
                // back to the original password later.
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();

        userRepository.save(user);
        log.info("User created: username={}, role={}", user.getUsername(), user.getRole());
    }

    public LoginResponse login(LoginRequest request) {
        log.info("Login attempt for username={}", request.getUsername());

        // This line does the actual password check: Spring Security
        // loads the user via CustomUserDetailsService, then compares
        // the submitted password against the stored BCrypt hash. If
        // they don't match, it throws BadCredentialsException, caught
        // by GlobalExceptionHandler.
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found after successful authentication"));

        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities("ROLE_" + user.getRole().name())
                .build();

        String token = jwtService.generateToken(userDetails);
        log.info("Login successful for username={}", user.getUsername());

        return LoginResponse.builder()
                .token(token)
                .username(user.getUsername())
                .role(user.getRole().name())
                .build();
    }
}
