package com.cloe.courier.util;

import com.cloe.courier.configuration.Constants;
import com.cloe.courier.model.CustomUserDetails;
import com.cloe.courier.model.entity.Role;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Slf4j
@Component
public class JWTGenerator {

    @Autowired
    private Constants vars;

    public String getToken(Authentication auth) {
        List<Role> roles = ((CustomUserDetails) auth.getPrincipal()).getRoles();
        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", roles);
        return Jwts.builder()
                .claims(claims)
                .subject(auth.getName())
                .issuedAt(new Date())
                .expiration(Date.from(Instant.now().plus(vars.getExpiration(), ChronoUnit.DAYS)))
                .signWith(vars.getKey())
                .compact();
    }

    public Claims extractClaims(String token) throws ExpiredJwtException, JwtException, IllegalArgumentException {
        return Jwts.parser()
                .verifyWith(vars.getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getUsernameFromToken(String token) {
        return extractClaims(token).getSubject();
    }

    public List<Role> getRolesFromToken(String token) {
        Claims claims = this.extractClaims(token);
        return claims.containsKey("roles") ? claims.get("roles", List.class) : new ArrayList<>();
    }

    public boolean isTokenExpired(String token) {
        return this.extractClaims(token).getExpiration().before(new Date());
    }

    public boolean validateToken(String token) {
        return !this.isTokenExpired(token);
    }
}
