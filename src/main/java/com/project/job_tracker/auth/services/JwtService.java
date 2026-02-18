package com.project.job_tracker.auth.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {
    private final Logger logger = LoggerFactory.getLogger(JwtService.class);
    private final String secret_key = "qwertyuiopasdfghjklzxcvbnm1234567890";

    private SecretKey getSignKey() {
        logger.info("Logger :: Generating secret key.");
        return Keys.hmacShaKeyFor(secret_key.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String email){
        long expiration = 1000 * 60 * 60;
        logger.info("Logger:: Generating token");
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSignKey())
                .compact();
    }

    public String extractEmail(String token){
        return extractAllClaims(token).getSubject();
    }

    public boolean isTokenValid(String token, String email){
        String extractedEmail = extractEmail(token);
        logger.info("Logger:: Checking logger validity.");
        return extractedEmail.equals(email) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        try {
            logger.info("Logger:: Checking token expiration.");
            return extractAllClaims(token)
                    .getExpiration()
                    .before(new Date());
        } catch (ExpiredJwtException e) {
            logger.error("Logger:: Token expired.");

            return true;
        }
    }

    private Claims extractAllClaims(String token) {
        logger.info("Logger :: extracting all claims.");
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }


}
