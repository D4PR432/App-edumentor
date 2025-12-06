package com.microservicio.alumnos.microservicio_alumnos.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Document(collection = "alumnos")
@Data
public class Alumnos {
    @Id
    private String id;
    private String nombre;
    private String matricula;
    private String tema;
    private String materiaId;
    private String grupoId;
    private String profesorId;
    private String usuarioId;
    private Boolean estatus; 
}
