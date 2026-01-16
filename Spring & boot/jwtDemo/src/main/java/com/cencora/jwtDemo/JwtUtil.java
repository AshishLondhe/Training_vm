package com.cencora.jwtDemo;

import java.time.LocalDate;

import java.time.ZoneId;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;

import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.SignatureAlgorithm;

import io.jsonwebtoken.security.Keys;

@Component

public class JwtUtil {

    private static final String SECRET = "mysecretkeymysecretkeymysecretkeymysecretkeymysecretkey";

    public String generateToken(String username) {

        LocalDate issuedAt=LocalDate.now();

        LocalDate expiration=issuedAt.plusDays(1);

        return Jwts.builder()

                .setSubject(username)

                .setIssuedAt(Date.from(issuedAt.atStartOfDay(ZoneId.systemDefault()).toInstant()))

                .setExpiration(Date.from(expiration.atStartOfDay(ZoneId.systemDefault()).toInstant()))

                .signWith(Keys.hmacShaKeyFor(SECRET.getBytes()), SignatureAlgorithm.HS256)

                .compact();

    }

    public String extractUsername(String token) {

        return Jwts.parserBuilder()

                .setSigningKey(SECRET.getBytes())

                .build()

                .parseClaimsJws(token)

                .getBody()

                .getSubject();

    }

}
