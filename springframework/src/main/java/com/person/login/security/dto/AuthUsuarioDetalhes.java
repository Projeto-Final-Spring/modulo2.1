package com.person.login.security.dto;

import com.person.login.entity.Usuario;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

public record AuthUsuarioDetalhes(Usuario usuario) implements UserDetails {
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    @Override
    public String getPassword() {
        return usuario.senha();
    }

    @Override
    public String getUsername() {
        return usuario.nomeUsuario();
    }
}
