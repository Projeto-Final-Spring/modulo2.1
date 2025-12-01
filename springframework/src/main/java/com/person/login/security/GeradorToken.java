package com.person.login.security;

import com.person.login.entity.Token;
import com.person.login.entity.Usuario;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

@Component
public class GeradorToken {
    private final AuthenticationManager manager;
    private final SegurancaJWT jwtSecurity;
    private final UserDetailsService userLoader;

    public GeradorToken(SegurancaJWT jwtSecurity, UserDetailsService userLoader, AuthenticationManager manager) {
        this.jwtSecurity = jwtSecurity;
        this.userLoader = userLoader;
        this.manager = manager;
    }

    public Token gerar(Usuario usuario) {
        UsernamePasswordAuthenticationToken loginToken = new UsernamePasswordAuthenticationToken(usuario.nomeUsuario(), usuario.senha());
        manager.authenticate(loginToken);
        UserDetails detalhesUser = userLoader.loadUserByUsername(usuario.nomeUsuario());
        String jwt = jwtSecurity.criarToken(detalhesUser);
        return new Token(jwt);
    }
}
