package com.palakkal.blogapi.security.authtoken;

import com.palakkal.blogapi.security.jwt.JwtAuthentication;
import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AuthTokenAuthenticationManager implements AuthenticationManager {

    private final AuthTokenService authTokenService;

    public AuthTokenAuthenticationManager(AuthTokenService authTokenService) {
        this.authTokenService = authTokenService;
    }

    @Override
    public Authentication authenticate(@NonNull Authentication authentication) throws AuthenticationException {
        if (authentication instanceof AuthTokenAuthentication authTokenAuthentication) {
            String token = authTokenAuthentication.getCredentials();
            if (token != null) {
                var user = authTokenService.getUserFromToken(UUID.fromString(token));
                authTokenAuthentication.setUserId(user.getId());
                authTokenAuthentication.setAuthenticated(true);
                return authTokenAuthentication;
            }
        }
        String jwt = (String)authentication.getCredentials();
        return new JwtAuthentication(jwt);
    }
}
