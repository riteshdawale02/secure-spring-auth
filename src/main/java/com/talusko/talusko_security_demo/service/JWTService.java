package com.talusko.talusko_security_demo.service;

import java.security.Key;
import java.util.Date;
import java.util.function.Function;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {

    private static final String SECRET_KEY = "y26b0K7ts08GNAyru1HGOZ/IR+2X4kFuKUZkwBwLYJg=";

    //validateToken() -> extractUsername() -> extractClaim() -> extractAllClaims()
    public String extractUserName(String token) {
        // extract the username from jwt token
        return extractClaim(token, Claims::getSubject);
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }

   private Claims extractAllClaims(String token) {
    return Jwts.parser()
               .setSigningKey(getKey())
               .build()
               .parseClaimsJws(token) // Returns a Jws<Claims> object
               .getPayload();            // Extracts the Claims from the Jws object
    }
    
    public boolean validateToken(String token, UserDetails userDetails) {
        try {
            final String userName = extractUserName(token);
            return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
        } catch (Exception e) {
            System.out.println("Invalid or expired token: " + e.getMessage());
            return false;
        }
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

     public String generateToken(String username) {
//      Map<String, Object> claims = new HashMap<>();   NOT NEDDED FOR SIMPLE AUTHENTICATION -> username IS ENOUGH.

    return Jwts.builder()
            //.claims(claims)
            .subject(username)
            .issuedAt(new Date(System.currentTimeMillis()))
            .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 5)) // 5 Minute
            .signWith(getKey()) 
            .compact();        
    }

    private Key getKey() {

        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);

        return Keys.hmacShaKeyFor(keyBytes);
    }


}