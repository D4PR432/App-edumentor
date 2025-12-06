package com.microservicio.programas.microservicio_programas.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.microservicio.programas.microservicio_programas.entity.Programas;

public interface ProgramasRepository extends MongoRepository<Programas, String> {

}
