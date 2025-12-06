package com.microservicio.grupos.microservicio_grupos.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.microservicio.grupos.microservicio_grupos.entity.Grupos;

public interface GruposRepository extends MongoRepository<Grupos, String> {

}
