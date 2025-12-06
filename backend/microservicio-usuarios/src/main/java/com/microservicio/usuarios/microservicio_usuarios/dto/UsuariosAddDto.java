package com.microservicio.usuarios.microservicio_usuarios.dto;

import lombok.Data;

@Data
public class UsuariosAddDto {
    private String matricula;
    private String nombre;
    private String email;
    private String password;
    private String rol;
}