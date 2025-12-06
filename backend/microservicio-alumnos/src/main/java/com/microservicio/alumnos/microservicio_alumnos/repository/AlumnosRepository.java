package com.microservicio.alumnos.microservicio_alumnos.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.microservicio.alumnos.microservicio_alumnos.entity.Alumnos;
import java.util.Optional;

public interface AlumnosRepository extends MongoRepository<Alumnos, String> {

	Optional<Alumnos> findByNombre(String nombre);

	Optional<Alumnos> findByUsuarioId(String usuarioId);

}
