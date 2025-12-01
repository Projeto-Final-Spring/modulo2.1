package com.person.login.entity;

public record Usuario(
    String id,
    String nomeUsuario,
    String senha,
    String email
) {
}