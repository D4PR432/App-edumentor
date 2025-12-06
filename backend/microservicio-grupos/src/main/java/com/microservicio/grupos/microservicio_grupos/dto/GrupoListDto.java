package com.microservicio.grupos.microservicio_grupos.dto;

import lombok.Data;

@Data
public class GrupoListDto {
    private String id;
    private String nombre;
    private String clave;
    private Boolean estatus;
    private String programaId;
}
