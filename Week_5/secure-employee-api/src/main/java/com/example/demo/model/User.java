package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * A registered user of the system. "password" holds a BCrypt HASH,
 * never the plain-text password - see AuthService for where the
 * hashing happens.
 *
 * "role" drives AUTHORIZATION (what a logged-in user is allowed to
 * do), separate from AUTHENTICATION (proving who they are via
 * username/password). See Role.java and SecurityConfig.java.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "users")
public class User {

    @Id
    private String id;
    private String username;
    private String email;
    private String password; // BCrypt HASH, never plain text
    private Role role;
}
