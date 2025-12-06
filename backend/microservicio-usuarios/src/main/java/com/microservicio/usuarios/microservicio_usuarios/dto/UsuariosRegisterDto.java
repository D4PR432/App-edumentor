package com.microservicio.usuarios.microservicio_usuarios.dto;

import lombok.Data;

@Data
public class UsuariosRegisterDto {
    private String id;
    private String email;
    private String password;
    private String rol;
}
