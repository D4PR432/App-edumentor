package com.microservicio.profesores.microservicio_profesores.dto;

import lombok.Data;

@Data
public class ProfesorListDto {
    private String id;
    private String nombre;
    private Boolean estatus; 
}
