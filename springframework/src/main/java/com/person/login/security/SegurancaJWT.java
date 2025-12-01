package com.person.login.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class SegurancaJWT {
    private static final String SEGREDO = "u7x!A$9zLq#2vNf@eR6tYpWmZcXbGdQh";
    private static final long VALIDADE = 2L * 600 * 1000;

    private SecretKey gerarChave() {
        return Keys.hmacShaKeyFor(SEGREDO.getBytes());
    }

    public String criarToken(UserDetails usuario) {
        Date agora = new Date();
        SecretKey chave = gerarChave();

        return Jwts.builder().subject(usuario.getUsername()).issuedAt(agora).expiration(new Date(agora.getTime() + VALIDADE))
                .signWith(chave, Jwts.SIG.HS256)
                .compact();
    }

    public String extrairUsuario(String token) {
        return obterClaims(token).getSubject();
    }

    public boolean expirou(String token) {
        return obterClaims(token).getExpiration().before(new Date());
    }

    public boolean validar(String token, UserDetails usuario) {
        return extrairUsuario(token).equals(usuario.getUsername()) && !expirou(token);
    }

    private Claims obterClaims(String token) {
        SecretKey chave = gerarChave();
        return Jwts.parser().verifyWith(chave).build().parseSignedClaims(token).getPayload();
    }
}
