package com.example.springbootapp.auth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

/**
 * JWT 생성 + 파싱 유틸
 * - HS256 서명
 * - createToken(...) : 토큰 생성
 * - parseClaims(token) : 서명/만료 검증 후 Claims 반환 (검증 실패 시 JwtException 던짐)
 */
@Component
public class JwtProvider {

    private final Key key;
    private final long expiryMillis;

    public JwtProvider(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiry-minutes}") long expiryMinutes
    ) {
        // secret은 최소 32바이트 이상 권장(256bit)
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expiryMillis = expiryMinutes * 60_000L;
    }

    /** role: GUARDIAN/CAREGIVER, subjectId: guardianId/caregiverId */
    public String createToken(String role, Long subjectId, String username) {
        long now = System.currentTimeMillis();
        return Jwts.builder()
                .setSubject(String.valueOf(subjectId))
                .claim("role", role)
                .claim("username", username)
                .setIssuedAt(new Date(now))
                .setExpiration(new Date(now + expiryMillis))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /** HS256 서명 검증 + 만료 체크 후 Claims 반환 (검증 실패 시 JwtException) */
    public Claims parseClaims(String token) throws JwtException {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
