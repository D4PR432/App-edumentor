package com.materias.materias.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "materias")
public class Materias {

    @Id
    private String id;

    private String clave;

    private String nombre;

    private String descripcion;

    private Boolean activo = true;
}
