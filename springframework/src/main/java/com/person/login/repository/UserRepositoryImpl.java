package com.person.login.repository;

import com.person.login.entity.Usuario;
import com.person.login.repository.adapter.UsuarioRepositorioAdaptador;
import com.person.login.repository.client.UsuarioRepositorioMongodb;
import com.person.login.repository.orm.UsuarioOrm;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepositoryImpl implements RepositorioUsuario {
    private final UsuarioRepositorioMongodb repository;
    private final PasswordEncoder encoder;

    public UserRepositoryImpl(UsuarioRepositorioMongodb repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @Override
    public Usuario registrar(Usuario user) {
        try {
            UsuarioOrm orm = repository.save(UsuarioRepositorioAdaptador.cast(user));
            return UsuarioRepositorioAdaptador.cast(orm, encoder);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public Usuario buscarPorNomeUsuario(String nomeUsuario) {
        try {
            Optional<UsuarioOrm> optional = repository.findByNomeUsuario(nomeUsuario);
            if (optional.isEmpty()) {
                throw new UsernameNotFoundException("Usuario não encontrado");
            }
            return UsuarioRepositorioAdaptador.cast(optional.get(), encoder);
        } catch (UsernameNotFoundException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
