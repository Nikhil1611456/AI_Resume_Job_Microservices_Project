package com.example.job_portal_ApiGateway.JWT;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

@Service
public class JwtUtil {

    private final SecretKey secretKey= Keys.hmacShaKeyFor((JwtConstant.JWT_SECRET_KEY).getBytes());



    // ✅ GATEWAY ONLY NEEDS TO VALIDATE TOKEN
    public Boolean validateToken(String token) {
        try {
            extractAllClaims(token);
            System.out.println( "Token is valid");
            return true;
        } catch (ExpiredJwtException e) {
            throw new RuntimeException("Token Expired");
        } catch (UnsupportedJwtException e) {
            throw new RuntimeException("Unsupported JWT");
        } catch (MalformedJwtException e) {
            throw new RuntimeException("Malformed JWT");
        }  catch (IllegalArgumentException e) {
            throw new RuntimeException("Empty or null token");
        }       // throws exception if invalid
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build().parseSignedClaims(token).getPayload();
    }
    public String extractUsername(String token) {
        return extractAllClaims(token).get("username").toString();
    }
    public String extractRole(String token) {
        return extractAllClaims(token).get("role").toString();
    }
    public String extractAuthorities(String token) {
        Object role = extractAllClaims(token).get("role");
        return role == null ? "" : role.toString();
    }
    public String extractId(String token) {
        return extractAllClaims(token).get("id").toString();
    }


}
