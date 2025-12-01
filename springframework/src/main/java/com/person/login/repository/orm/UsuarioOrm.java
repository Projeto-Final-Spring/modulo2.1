package com.person.login.repository.orm;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
public record UsuarioOrm(
        @Id
        String id,
        String nomeUsuario,
        String email,
        String senha
) {
}
