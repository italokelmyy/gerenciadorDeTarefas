package com.github.com.italokelmyy.gerenciadorDeTarefas.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.function.Function;

@Component
public class JwtUtil {
    private final JwtConfig jwtConfig;


    @Autowired
    public JwtUtil(JwtConfig jwtConfig) {
        this.jwtConfig = jwtConfig;
    }


    public String generadorDeKey(UserDetails user) {
        return Jwts.builder()
                .signWith(jwtConfig.secretKey())
                .subject(user.getUsername())
                .expiration(new Date(System.currentTimeMillis() + jwtConfig.getExpiration()))
                .issuedAt(new Date())
                .compact();
    }


    public Claims extrairAllClaims(String key) {
        return Jwts.parser()
                .verifyWith(jwtConfig.secretKey())
                .build()
                .parseSignedClaims(key)
                .getPayload();
    }


    public <T> T extrairClaims(String key, Function<Claims, T> resolver) {
        return resolver.apply(extrairAllClaims(key));
    }


    public boolean validarDataDaKey(String key, UserDetails user) {
        String usuario = extrairClaims(key, Claims::getSubject);
        return usuario.equals(user.getUsername()) && isValidado(key);
    }


    public boolean isValidado(String key) {
        return extrairClaims(key, Claims::getExpiration).before(new Date());
    }




}
