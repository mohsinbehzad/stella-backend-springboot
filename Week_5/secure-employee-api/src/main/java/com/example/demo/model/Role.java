package com.example.demo.model;

/**
 * The two roles from your notes: ADMIN and USER.
 *
 * Spring Security expects role names prefixed with "ROLE_" internally
 * (e.g. ROLE_ADMIN), but we keep this enum clean as ADMIN/USER and
 * add the prefix only where Spring Security needs it - see
 * JwtAuthenticationFilter and SecurityConfig.
 */
public enum Role {
    ADMIN,
    USER
}
