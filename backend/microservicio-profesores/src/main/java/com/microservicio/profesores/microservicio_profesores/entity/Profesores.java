package com.microservicio.profesores.microservicio_profesores.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "profesores")
public class Profesores {
    @Id
    private String id;
    private String nombre;
    private Boolean estatus; 
}
