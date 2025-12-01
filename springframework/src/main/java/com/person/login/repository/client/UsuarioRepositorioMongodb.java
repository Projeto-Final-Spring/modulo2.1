package com.person.login.repository.client;

import com.person.login.repository.orm.UsuarioOrm;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepositorioMongodb extends MongoRepository<UsuarioOrm, String> {
    Optional<UsuarioOrm> findByNomeUsuario(String nomeUsuario);
}
