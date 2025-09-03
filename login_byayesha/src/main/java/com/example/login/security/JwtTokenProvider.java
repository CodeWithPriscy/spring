package com.example.login.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class for generating, validating, and extracting information from JWT tokens.
 * This version is for the **login microservice**, so its primary role is to **create** tokens.
 */
@Component
public class JwtTokenProvider {

    private static final Logger logger = LoggerFactory.getLogger(JwtTokenProvider.class);

    @Value("${app.jwtSecret}") // Secret key for signing tokens, read from application.properties
    private String jwtSecret;

    @Value("${app.jwtExpirationInMs}") // Token expiration time, read from application.properties
    private int jwtExpirationInMs;

    /**
     * Retrieves the signing key used for JWTs.
     * @return SecretKey for JWT signing.
     */
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

    /**
     * Creates a new JWT token for a given user ID and roles.
     * @param userId The ID of the user (engineer's engId) for whom the token is generated.
     * @param roles A list of roles assigned to the user (e.g., "ROLE_ENGINEER").
     * @return The generated JWT token string.
     */
    public String createToken(String userId, List<String> roles) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationInMs);

        Claims claims = Jwts.claims().setSubject(userId);
        claims.put("roles", roles); // Store roles in the token claims

        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(new Date())
                .setExpiration(expiryDate)
                .signWith(getSigningKey(), SignatureAlgorithm.HS512) // Sign with HMAC-SHA512
                .compact();
    }

    /**
     * Validates a JWT token. (Less used here, but good for internal consistency if needed)
     * @param authToken The JWT token string to validate.
     * @return true if the token is valid, false otherwise.
     */
    public boolean validateToken(String authToken) {
        try {
            Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(authToken);
            return true;
        } catch (io.jsonwebtoken.security.SignatureException ex) {
            logger.error("Invalid JWT signature");
        } catch (MalformedJwtException ex) {
            logger.error("Invalid JWT token");
        } catch (ExpiredJwtException ex) {
        logger.error("Expired JWT token");
        } catch (UnsupportedJwtException ex) {
            logger.error("Unsupported JWT token");
        } catch (IllegalArgumentException ex) {
            logger.error("JWT claims string is empty.");
        }
        return false;
    }
}

