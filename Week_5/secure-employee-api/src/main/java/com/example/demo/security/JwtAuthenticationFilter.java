package com.example.demo.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * OncePerRequestFilter runs exactly once per incoming HTTP request,
 * BEFORE it reaches any @RestController. This is the gatekeeper from
 * your notes:
 *
 *   Request -> JwtAuthenticationFilter -> (valid token?) -> Controller
 *
 * Flow:
 *   1. Read the "Authorization: Bearer <token>" header
 *   2. If present, extract the username from the token
 *   3. Load that user's details (via CustomUserDetailsService)
 *   4. Verify the token is genuinely valid for that user
 *   5. If valid, tell Spring Security "this request is authenticated
 *      as this user" by populating the SecurityContextHolder
 *
 * If any step is missing/invalid, we simply don't authenticate the
 * request - SecurityConfig's rules then decide whether an
 * unauthenticated request is allowed to proceed (e.g. /auth/** is
 * public) or gets rejected with 401/403.
 */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");

        // No "Bearer " header at all -> let the request continue
        // unauthenticated; SecurityConfig decides if that's allowed.
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        final String jwt = authHeader.substring(7); // strip "Bearer " prefix
        final String username = jwtService.extractUsername(jwt);

        // Only attempt authentication if we found a username AND the
        // request isn't already authenticated (avoids redundant work).
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            if (jwtService.isTokenValid(jwt, userDetails)) {
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities()
                );
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);
    }
}
