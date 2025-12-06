package com.microservicio.usuarios.microservicio_usuarios.dto;

import lombok.Data;

@Data
public class UsuariosByIdDto {
    private String id;
    private String matricula;
    private String nombre;
    private String email;
    private String rol;
    private Boolean estatus;

    public UsuariosByIdDto() {}

    public UsuariosByIdDto(String id, String matricula, String nombre, String email, String rol, Boolean estatus) {
        this.id = id;
        this.matricula = matricula;
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
        this.estatus = estatus;
    }
}
