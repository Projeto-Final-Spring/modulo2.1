package com.person.login.controller;

import com.person.login.controller.adapter.UsuarioControllerAdaptador;
import com.person.login.controller.request.RequisicaoUsuario;
import com.person.login.controller.response.RespostaUsuario;
import com.person.login.entity.Usuario;
import com.person.login.repository.RepositorioUsuario;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/modulo2/v1/auth/usuario")
public class UsuarioController {
    private final RepositorioUsuario repositorio;

    public UsuarioController(RepositorioUsuario repositorio) {
        this.repositorio = repositorio;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/salvar")
    public RespostaUsuario registrar(@RequestBody RequisicaoUsuario dados) {

        Usuario usuario = repositorio.registrar(
                UsuarioControllerAdaptador.cast(dados)
        );

        return new RespostaUsuario(
                usuario.id(),
                usuario.nomeUsuario(),
                usuario.email()
        );
    }
}
