package com.person.login.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtFiltroAutenticacao extends OncePerRequestFilter {
    private final SegurancaJWT jwtServico;
    private final UserDetailsService usuarioService;

    public JwtFiltroAutenticacao(SegurancaJWT jwtServico, UserDetailsService usuarioService) {
        this.jwtServico = jwtServico;
        this.usuarioService = usuarioService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest requisicao, HttpServletResponse resposta, FilterChain cadeia) throws ServletException, IOException {
        String authorization = requisicao.getHeader("Authorization");

        if (authorization != null && authorization.startsWith("Bearer ")) {
            String token = authorization.substring(7);
            String usuario = jwtServico.extrairUsuario(token);

            if (usuario != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails detalhes = usuarioService.loadUserByUsername(usuario);

                if (jwtServico.validar(token, detalhes)) {
                    UsernamePasswordAuthenticationToken autenticado = new UsernamePasswordAuthenticationToken(detalhes, null, detalhes.getAuthorities());
                    autenticado.setDetails(new WebAuthenticationDetailsSource().buildDetails(requisicao));
                    SecurityContextHolder.getContext().setAuthentication(autenticado);
                }
            }
        }

        cadeia.doFilter(requisicao, resposta);
    }
}
