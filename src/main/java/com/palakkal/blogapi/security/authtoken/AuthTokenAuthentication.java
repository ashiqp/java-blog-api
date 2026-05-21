package com.palakkal.blogapi.security.authtoken;

import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@Getter
@Setter
public class AuthTokenAuthentication implements Authentication {

    private final String token;
    private Integer userId;
    private boolean isAuthenticated;

    public AuthTokenAuthentication(String token) {
        this.token = token;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    @Override
    public String getCredentials() {
        // This is where we return the string/token that is used for authentication
        return token;
    }

    @Override
    public Object getDetails() {
        // TODO: not needed for now
        return null;
    }

    @Override
    public Integer getPrincipal() {
        // This is where we return the user/client who is getting authenticated
        return userId;
    }

    @Override
    public boolean isAuthenticated() {
        return isAuthenticated;
    }

    @Override
    public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
        this.isAuthenticated = isAuthenticated;
    }

    @Override
    public String getName() {
        return null;
    }
}
