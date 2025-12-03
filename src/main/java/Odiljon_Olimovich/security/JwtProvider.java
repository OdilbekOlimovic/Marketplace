package Odiljon_Olimovich.security;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtProvider {

    private final String secret="tgqwoeiwqiofowfnqwefqwpofinqfqwfwefqwef";
    private final Long expiration=1000*60*60*5L;

    private SecretKey key;

    @PostConstruct
    public void init() {
        key= Keys.hmacShaKeyFor(Base64.getEncoder().encode(secret.getBytes()));
    }

    public String createToken(String email) {
        return Jwts.builder()
                .signWith(key)
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+expiration))
                .compact();
    }
}
