package com.example.demosecurity.security;

import com.example.demosecurity.entities.Dipendente;
import com.example.demosecurity.exceptions.UnauthorizedException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JWTTools {

    @Value("${jwt.secret}")
    private String secret;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(Dipendente dipendente) {
        long now = System.currentTimeMillis();

        return Jwts.builder()
                .setIssuedAt(new Date(System.currentTimeMillis())) //data di emissione
                .setExpiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 7)) // 7 giorni
                .setSubject(String.valueOf(dipendente.getId())) //subject a chi apaprtiene il token mettendo id utente
                .signWith(getKey()) //firmo il token dando il segreto che il server conosce
                .compact();
    }

    public void verifyToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getKey())
                    .build()
                    .parseClaimsJws(token); // valida firma + scadenza
        } catch (Exception ex) {
            throw new UnauthorizedException("Problemi con il token, rifai il login");
        }
    }
}
