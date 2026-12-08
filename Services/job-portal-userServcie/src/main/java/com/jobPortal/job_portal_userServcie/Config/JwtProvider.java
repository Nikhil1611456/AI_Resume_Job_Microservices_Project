package com.jobPortal.job_portal_userServcie.Config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.*;
@Service
public class JwtProvider {
    private static final String JWT_SECRET_KEY = "my-super-secret-key-for-jwt-token-generation-2026";

    private final SecretKey secretKey= Keys.hmacShaKeyFor((JWT_SECRET_KEY).getBytes());

    public String generateJwtToken(Authentication authentication, Long userId){
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        String role=populateAuthorities(authorities);
        return Jwts.builder()
                .subject(authentication.getName())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 86400000))
                .claim("role", role)
                .claim("id", userId)
                .claim("username", authentication.getName())
                .signWith(secretKey)
                .compact();
    }

    private String populateAuthorities(Collection<? extends GrantedAuthority> authorities) {
        Set<String> roles = new HashSet<>();
        for (GrantedAuthority grantedAuthority : authorities) {
            roles.add(grantedAuthority.getAuthority());
        }
        return String.join(",", roles);
    }
}
