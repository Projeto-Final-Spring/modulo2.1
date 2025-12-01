package com.person.login.controller.adapter;

import com.person.login.controller.request.RequisicaoUsuario;
import com.person.login.entity.Usuario;

import java.util.UUID;

public class UsuarioControllerAdaptador {
    private UsuarioControllerAdaptador() {}

    public static Usuario cast(RequisicaoUsuario request) {
        return new Usuario(
                UUID.randomUUID().toString(),
                request.nomeUSuario(),
                request.senha(),
                request.email()
        );
    }
}