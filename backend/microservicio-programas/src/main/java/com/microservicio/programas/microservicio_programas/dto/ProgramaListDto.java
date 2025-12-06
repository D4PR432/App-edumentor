package com.microservicio.programas.microservicio_programas.dto;

import lombok.Data;

@Data
public class ProgramaListDto {
    private String id;
    private String nombre;
    private String descripcion;
    private String clave;
    private Boolean estatus;
}
