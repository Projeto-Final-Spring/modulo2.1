package com.person.login.repository.adapter;

import com.person.login.entity.Usuario;
import com.person.login.repository.orm.UsuarioOrm;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UsuarioRepositorioAdaptador {
    private UsuarioRepositorioAdaptador() {
    }

    public static Usuario cast(UsuarioOrm orm, PasswordEncoder passwordEncoder) {
        return new Usuario(
                orm.id(),
                orm.nomeUsuario(),
                passwordEncoder.encode(orm.senha()),
                orm.email()
        );
    }


    public static UsuarioOrm cast(Usuario user) {
        return new UsuarioOrm(
                user.id(),
                user.nomeUsuario(),
                user.email(),
                user.senha()
        );
    }
}
