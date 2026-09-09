package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * What the client receives after a successful login: the JWT itself,
 * plus a bit of context so the frontend doesn't need to decode the
 * token just to know who's logged in and what they can do.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
    private String token;
    private String username;
    private String role;
}
