
package com.healthinsurance.service;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private final Key secretKey = Keys.hmacShaKeyFor(
		    io.jsonwebtoken.io.Decoders.BASE64.decode(
		        "bXlTZWNyZXRLZXlGb3JIU0EyNTZTaWduYXR1cmVLRXlIZWFsdGhJbnN1cmFuY2U="));
    public String generateToken(String email) {

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(secretKey)
                .compact();
    }

    public String extractEmail(String token) {

        return Jwts.parser()
                .verifyWith((javax.crypto.SecretKey) secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean validateToken(String token, String email) {

        try {
            String tokenEmail = extractEmail(token);
            return tokenEmail.equals(email);
        } catch (Exception e) {
            return false;
        }
    }
}
