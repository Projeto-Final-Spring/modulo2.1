package com.person.login.repository;

import com.person.login.entity.Usuario;

public interface RepositorioUsuario {
    Usuario registrar(Usuario user);
    Usuario buscarPorNomeUsuario(String username);
}