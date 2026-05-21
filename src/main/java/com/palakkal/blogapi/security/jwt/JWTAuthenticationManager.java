package com.palakkal.blogapi.security.jwt;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;

public class JWTAuthenticationManager implements AuthenticationManager {

    private final JWTService jwtService = new JWTService();

    @Override
    public Authentication authenticate(Authentication authentication) {
        if (authentication instanceof JwtAuthentication) {
            var jwtAuthentication = (JwtAuthentication)authentication;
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