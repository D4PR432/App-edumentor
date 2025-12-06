package com.microservicio.alumnos.microservicio_alumnos.dto;

import lombok.Data;

@Data
public class AlumnosAddDto {
    private String nombre;
    private String matricula;
    private String tema;
    private String materiaId;
    private String profesorId;
    private String usuarioId;
    private String grupoId;
}
