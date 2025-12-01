package com.person.login.controller.request;

public record RequisicaoUsuario(
        String nomeUSuario,
        String senha,
        String email
) {
}
