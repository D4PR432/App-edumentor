package com.microservicio.usuarios.microservicio_usuarios.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.microservicio.usuarios.microservicio_usuarios.entity.Usuarios;

public interface UsuariosRepository extends MongoRepository<Usuarios, String> {
    Optional<Usuarios> findByEmail(String email);
}
