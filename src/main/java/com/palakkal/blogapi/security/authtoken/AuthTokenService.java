package com.palakkal.blogapi.security.authtoken;

import com.palakkal.blogapi.users.UserEntity;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthTokenService {
    private final AuthTokenRepository authTokenRepository;

    public AuthTokenService(AuthTokenRepository authTokenRepository) {
        this.authTokenRepository = authTokenRepository;
    }

    public UUID createAuthToken(UserEntity user) {
        AuthTokenEntity authTokenEntity = new AuthTokenEntity();
        authTokenEntity.setUser(user);
        authTokenRepository.save(authTokenEntity);
        return authTokenEntity.getId();
    }

    public UserEntity getUserFromToken(UUID token) {
        return authTokenRepository
                .findById(token)
                .map(AuthTokenEntity::getUser)
                .orElseThrow(() -> new RuntimeException("Invalid auth token"));
    }
}
