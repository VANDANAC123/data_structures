package com.example.demo.Utility;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;

@Configuration
public class JWTutility {

    Logger logs=LoggerFactory.getLogger(JWTutility.class);

    final String secretKey="abcdefghijklmnopqrstuvwxyz124ertyyrrreeee";

    public  String generateToken(String username, HashMap<String, String> claims) {
        String token = Jwts.builder().setClaims(claims).setSubject(username).setExpiration(new Date(System.currentTimeMillis() + 3600000)).signWith(
                        SignatureAlgorithm.HS256, decodedKey(secretKey))
                .compact();

        logs.info("Generated JWT Token: {}", token);
        return token;
    }

    public byte[] encodeToBase64(String secretKey)
    {
        return Base64.getEncoder().encode(secretKey.getBytes());
    }

    public SecretKey decodedKey(String secretKey) {
           byte[] encodeValue= encodeToBase64(secretKey);
        byte[] decodedKey = Base64.getDecoder().decode(encodeValue);
        return  Keys.hmacShaKeyFor(decodedKey);
    }

    public Claims validateToken(String token) {
        Claims claims = getClaims(token);
        if (claims.getExpiration().before(new Date(System.currentTimeMillis()))) {
            return null;
        } else {
            return claims;
        }
    }

    public Claims getClaims(String Token){
       return Jwts.parserBuilder().setSigningKey(decodedKey(secretKey)).build().parseClaimsJws(Token).getBody();
    }

    public String getSubject(String token){
        return Jwts.parserBuilder().setSigningKey(decodedKey(secretKey)).build().parseClaimsJws(token).getBody().getSubject();
    }

}
