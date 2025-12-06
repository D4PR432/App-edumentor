package com.microservicio.usuarios.microservicio_usuarios.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "usuarios")
public class Usuarios {
    @Id
    private String id;
    private String matricula;
    private String nombre;
    private String email;
    private String password;
    private String rol;
    private Boolean estatus = true;
}
