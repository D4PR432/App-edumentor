package com.microservicio.programas.microservicio_programas.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "programas")
public class Programas {
    @Id
    private String id;
    private String nombre;
    private String descripcion;
    private String clave;
    private Boolean estatus = true;
}
