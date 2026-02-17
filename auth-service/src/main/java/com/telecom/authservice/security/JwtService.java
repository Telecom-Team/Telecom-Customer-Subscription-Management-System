package com.telecom.authservice.security;

import java.util.Date;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

  private final SecretKey key;
  private final long expirationMs;

  public JwtService(
      @Value("${app.jwt.secret}") String secret,
      @Value("${app.jwt.expiration:86400000}") long expirationMs
  ) {
    // secret should be 32+ chars for HS256
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.expirationMs = expirationMs;
  }

  public String generateToken(Long userId, String email, String role) {
    Date now = new Date();
    Date exp = new Date(now.getTime() + expirationMs);

    return Jwts.builder()
        .setSubject(email)
        .setIssuedAt(now)
        .setExpiration(exp)
        .addClaims(Map.of(
            "userId", userId,
            "role", role
        ))
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }
}
