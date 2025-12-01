package com.person.login.security;

import com.person.login.entity.Usuario;
import com.person.login.repository.RepositorioUsuario;
import com.person.login.security.dto.AuthUsuarioDetalhes;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class DetalhesUsuarioSecurity implements UserDetailsService {
    private final RepositorioUsuario repository;
    public DetalhesUsuarioSecurity(RepositorioUsuario repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario user = repository.buscarPorNomeUsuario(username);
        return new AuthUsuarioDetalhes(user);
    }
}
