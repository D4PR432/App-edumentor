package com.microservicio.grupos.microservicio_grupos.dto;

import lombok.Data;

@Data
public class GrupoAddDto {
    private String nombre;
    private String clave;
    private String programaId;
}
