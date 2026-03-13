package com.haftu.jwt_auth.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    // IMPORTANT: Keys must be at least 256 bits (32 characters) for HS256
    private final String SECRET_STRING = "mySecretKey12345678901234567890123456789012";
    private final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_STRING.getBytes(StandardCharsets.UTF_8));

    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username) // renamed from setSubject
                .issuedAt(new Date()) // renamed from setIssuedAt
                .expiration(new Date(System.currentTimeMillis() + 86400000)) // renamed from setExpiration
                .signWith(SECRET_KEY) // pass the SecretKey object directly
                .compact();
    }

    public String extractUsername(String token) {
        return Jwts.parser() // renamed from parserBuilder()
                .verifyWith(SECRET_KEY) // renamed from setSigningKey()
                .build()
                .parseSignedClaims(token) // renamed from parseClaimsJws()
                .getPayload() // renamed from getBody()
                .getSubject();
    }
}
