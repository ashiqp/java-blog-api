package com.palakkal.blogapi.security.jwt;

import com.palakkal.blogapi.security.CommonAuthenticationSuccessHandler;
import org.springframework.security.web.authentication.AuthenticationFilter;
import org.springframework.stereotype.Component;

@Component
public class JWTAuthenticationFilter extends AuthenticationFilter {

    public JWTAuthenticationFilter(JWTAuthenticationManager jwtAuthenticationManager,
            JWTAuthenticationConverter jwtAuthenticationConverter,
            CommonAuthenticationSuccessHandler commonAuthenticationSuccessHandler) {
        super(jwtAuthenticationManager, jwtAuthenticationConverter);
        setSuccessHandler(commonAuthenticationSuccessHandler);
    }
}
