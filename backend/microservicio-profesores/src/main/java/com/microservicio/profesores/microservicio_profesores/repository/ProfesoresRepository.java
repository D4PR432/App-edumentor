package com.microservicio.profesores.microservicio_profesores.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.microservicio.profesores.microservicio_profesores.entity.Profesores;

public interface ProfesoresRepository extends MongoRepository<Profesores, String> {

}
