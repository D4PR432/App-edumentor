package com.microservicio.alumnos.microservicio_alumnos.dto;

import com.microservicio.alumnos.microservicio_alumnos.entity.Alumnos;

import lombok.Data;


@Data
public class ListAlumnoDto {

    private String id;
    private String nombre;
    private String matricula;
    private String tema;
    private String materiaId;
    private String grupoId;
    private String profesorId;
    private String usuarioId;
    private Boolean estatus;

    // Constructor que recibe la entidad Alumnos
    public ListAlumnoDto(Alumnos alumno) {
        this.id = alumno.getId();
        this.nombre = alumno.getNombre();
        this.matricula = alumno.getMatricula();
        this.tema = alumno.getTema();
        this.materiaId = alumno.getMateriaId();
        this.grupoId = alumno.getGrupoId();
        this.profesorId = alumno.getProfesorId();
        this.usuarioId = alumno.getUsuarioId();
        this.estatus = alumno.getEstatus();
    }
    
}
