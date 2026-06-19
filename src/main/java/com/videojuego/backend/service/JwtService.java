package com.videojuego.backend.service;

import com.videojuego.backend.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Header;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {

    @Value("${security.jwt.expiration-minutes}")
    private long EXPIRATION_MINUTES;

    @Value("${security.jwt.expiration-key}")
    private String SECRET_KEY;

    public String generateToken(User user,Map<String, Object> extraClaims){

        Date issuedAt= new Date(System.currentTimeMillis());
        Date expiration= new Date(issuedAt.getTime()+(EXPIRATION_MINUTES*60*1000));

        System.out.println("Extra Claims: " + extraClaims);
         return  Jwts.builder()
                .setClaims(extraClaims)
                .setSubject(user.getUsername())
                .setIssuedAt(issuedAt)
                .setExpiration(expiration)
                .setHeaderParam(Header.TYPE, Header.JWT_TYPE)
                .signWith(generateValue(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key generateValue() {
        byte[] decoders= Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(decoders);
    }

    public  String extractUsername(String jwt){
        return extractAllClains(jwt).getSubject();
    }

    private Claims extractAllClains(String jwt) {
        return Jwts.parser().setSigningKey(generateValue()).build()
                .parseClaimsJws(jwt).getBody();
    }
}
