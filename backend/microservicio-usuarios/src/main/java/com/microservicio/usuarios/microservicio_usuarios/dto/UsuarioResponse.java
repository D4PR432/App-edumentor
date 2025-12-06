package com.microservicio.usuarios.microservicio_usuarios.dto;

import lombok.Data;

@Data
public class UsuarioResponse {
    private String id;
    private String email;
    private String password;
    private String rol;

    public UsuarioResponse() {
    }

    public UsuarioResponse(String id, String email, String password, String rol) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.rol = rol;
    }
}
