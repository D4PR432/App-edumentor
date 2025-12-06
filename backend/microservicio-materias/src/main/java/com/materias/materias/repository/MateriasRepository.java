package com.materias.materias.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.materias.materias.entity.Materias;

public interface MateriasRepository extends MongoRepository<Materias, String> {

}
