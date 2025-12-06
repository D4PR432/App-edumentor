package com.microservicio.alumnos.microservicio_alumnos.dto;

import lombok.Data;

@Data
public class AlumnosListDto {
    private String id;
    private String nombre;
    private String tema;
    private String materiaId;
    private String grupoId;
    private String profesorId;
    private String usuarioId;
    private Boolean estatus;
}
