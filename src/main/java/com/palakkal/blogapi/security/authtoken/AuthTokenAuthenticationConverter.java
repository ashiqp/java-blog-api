package com.palakkal.blogapi.security.authtoken;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationConverter;
import org.springframework.stereotype.Component;

@Component
public class AuthTokenAuthenticationConverter implements AuthenticationConverter {
    @Override
    public Authentication convert(HttpServletRequest request) {
        String authToken = request.getHeader("X-Auth-Token");
        if (authToken != null){
            return new AuthTokenAuthentication(authToken);
        }
        return null;
    }
}
