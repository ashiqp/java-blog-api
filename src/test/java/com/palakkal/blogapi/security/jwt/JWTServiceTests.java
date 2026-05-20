package com.palakkal.blogapi.security.jwt;

import com.palakkal.blogapi.security.jwt.JWTService;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JWTServiceTests {

    private final JWTService jwtService = new JWTService();

    @Test
    void canCreateJWTFromUserId() {
        var userId = 1122;
        var jwt = jwtService.createJWT(userId, new Date(1779265994), new Date(1779870794));
        System.out.println(jwt);
        assertEquals(
                "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMTIyIiwiaWF0IjoxNzc5MjY1LCJleHAiOjE3Nzk4NzB9"
                        + ".gc0L9mrJ1-O8PQmK5-asLgJjvcQPBOc0yaAxSdDlbJQ",
                jwt);
    }

    @Test
    void canVerifyJWT() {
        var jwt = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9"
                + ".eyJzdWIiOiIxMTIyIiwiaWF0IjoxNzc5MjY1MzMwLCJleHAiOjE3Nzk4NzAxMzB9"
                + ".0z7rcG5-_i4Swr3vfVxF5gmRNfseUSPHtqQvGAFOCBs";
        Integer username = jwtService.getUsername(jwt);
        assertEquals(1122, username);
    }

}
