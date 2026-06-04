package org.example.ss19_1;

import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.Test;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TokenServiceTest {

    @Test
    void accessTokenExpiresAfterFifteenMinutes() {
        TokenService tokenService = new TokenService();
        String token = tokenService.generateAccessToken("customer01");
        Claims claims = tokenService.getClaims(token);

        long actualExpirationMs = claims.getExpiration().getTime() - claims.getIssuedAt().getTime();

        assertEquals(TimeUnit.MINUTES.toMillis(15), actualExpirationMs);
        assertTrue(tokenService.validateToken(token));
    }
}
