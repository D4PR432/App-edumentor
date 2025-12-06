package com.microservicio.grupos.microservicio_grupos.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "grupos")
public class Grupos {
    @Id
    private String id;
    private String nombre;
    private String clave;
    private Boolean estatus = true;
    private String programaId;
}
