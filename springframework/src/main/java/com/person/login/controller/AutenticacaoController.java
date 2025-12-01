package com.person.login.controller;

import com.person.login.controller.adapter.UsuarioControllerAdaptador;
import com.person.login.controller.request.RequisicaoUsuario;
import com.person.login.controller.response.RespostaAutenticacao;
import com.person.login.entity.Token;
import com.person.login.security.GeradorToken;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/modulo2/v1/auth")
public class AutenticacaoController {
    private final GeradorToken tokenService;

    public AutenticacaoController(GeradorToken tokenService) {
        this.tokenService = tokenService;
    }

    @ResponseStatus(HttpStatus.OK)
    @PostMapping("/login")
    public RespostaAutenticacao autenticar(@RequestBody RequisicaoUsuario requisicao) {
        Token token = tokenService.gerar(
                UsuarioControllerAdaptador.cast(requisicao)
        );
        return new RespostaAutenticacao(token.value());
    }
}