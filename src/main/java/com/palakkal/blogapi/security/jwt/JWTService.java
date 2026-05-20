package com.palakkal.blogapi.security.jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JWTService {

    private final Algorithm algorithm = Algorithm.HMAC256("SECRET SIGNING KEY(should be in env config)");

    public String createJWT(Integer userId) {
        return createJWT(userId, new Date(), new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000L));
    }

    protected String createJWT(Integer userId, Date iat, Date expiry) {
        return JWT
                .create()
                .withSubject(userId.toString())
                .withIssuedAt(iat)
                .withExpiresAt(expiry) //7 days
                .sign(algorithm);
    }

    public Integer getUsername(String jwt) {
        DecodedJWT decodedJWT = JWT
                .require(algorithm)
                .build()
                .verify(jwt);
        return Integer.valueOf(decodedJWT.getSubject());
    }
}
