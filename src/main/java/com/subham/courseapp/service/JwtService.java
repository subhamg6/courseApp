package com.subham.courseapp.service;

import com.subham.courseapp.entity.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.*;

@Service
public class JwtService {
    private final SecretKey key;
    private final long expiry;

    public JwtService(@Value("${app.jwt.secret:}") String secret, @Value("${app.jwt.expiration-ms:86400000}") long expiry) {
        if (secret == null || secret.isBlank())
            throw new IllegalStateException("Set JWT_SECRET to Base64-encoded random bytes (at least 32 bytes).");
        byte[] b = Base64.getDecoder().decode(secret);
        if (b.length < 32) throw new IllegalStateException("JWT_SECRET must decode to at least 32 bytes.");
        key = Keys.hmacShaKeyFor(b);
        this.expiry = expiry;
    }

    public String create(User u) {
        Date now = new Date();
        return Jwts.builder().subject(u.getEmail()).claim("role", u.getRole().name()).issuedAt(now).expiration(new Date(now.getTime() + expiry)).signWith(key).compact();
    }

    public String username(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();
    }

    public boolean valid(String token) {
        try {
            username(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
