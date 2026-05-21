package com.palakkal.blogapi.security.jwt;

import org.jspecify.annotations.NonNull;
import org.springframework.context.annotation.Primary;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
@Primary
public class JWTAuthenticationManager implements AuthenticationManager {

    private final JWTService jwtService;

    public JWTAuthenticationManager(JWTService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public Authentication authenticate(@NonNull Authentication authentication) {
        if (authentication instanceof JwtAuthentication jwtAuthentication) {
            String token = jwtAuthentication.getCredentials();
            if (token != null) {
                var userId = jwtService.getUsername(token);
                jwtAuthentication.setUserId(userId);
                jwtAuthentication.setAuthenticated(true);
                return jwtAuthentication;
            }
        }
        String jwt = (String)authentication.getCredentials();
        return new JwtAuthentication(jwt);
    }
}