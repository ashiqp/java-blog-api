package com.palakkal.blogapi.security.authtoken;

import com.palakkal.blogapi.security.CommonAuthenticationSuccessHandler;
import org.springframework.security.web.authentication.AuthenticationFilter;
import org.springframework.stereotype.Component;

@Component
public class AuthTokenAuthenticationFilter extends AuthenticationFilter {
    public AuthTokenAuthenticationFilter(AuthTokenAuthenticationManager authTokenAuthenticationManager,
            AuthTokenAuthenticationConverter authTokenAuthenticationConverter,
            CommonAuthenticationSuccessHandler commonAuthenticationSuccessHandler) {
        super(authTokenAuthenticationManager, authTokenAuthenticationConverter);
        setSuccessHandler(commonAuthenticationSuccessHandler);
    }
}
