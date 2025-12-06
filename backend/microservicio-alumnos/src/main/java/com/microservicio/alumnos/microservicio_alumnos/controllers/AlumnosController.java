package com.microservicio.alumnos.microservicio_alumnos.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservicio.alumnos.microservicio_alumnos.dto.AlumnosAddDto;
import com.microservicio.alumnos.microservicio_alumnos.dto.AlumnosEditDto;
import com.microservicio.alumnos.microservicio_alumnos.dto.AlumnosListDto;
import com.microservicio.alumnos.microservicio_alumnos.dto.ListAlumnoDto;
import com.microservicio.alumnos.microservicio_alumnos.entity.Alumnos;
import com.microservicio.alumnos.microservicio_alumnos.service.AlumnosService;

@RestController
@RequestMapping("/api/alumnos")
public class AlumnosController {
    @Autowired
    private AlumnosService alumnosService;

    // Historia de usuario Listar usuarios
    @GetMapping("/listar-alumnos")
    public ResponseEntity<List<AlumnosListDto>> listarAlumnos() {
        List<AlumnosListDto> alumnos = alumnosService.listarAlumnos();
        return ResponseEntity.ok(alumnos);
    }

    // Editar Usuario - Adonai Lorenzo BMB
    @PutMapping("/editar-alumno/{id}")
    public ResponseEntity<Alumnos> editarAlumno(@PathVariable String id, @RequestBody AlumnosEditDto dto) {
        try {
            Alumnos alumnoUpdate = alumnosService.editarAlumno(id, dto);
            return ResponseEntity.ok(alumnoUpdate);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/solicitar-asesoria")
    public Alumnos agregarUsuario(@RequestBody AlumnosAddDto dto) {
        return alumnosService.solicitarAsesoria(dto);
    }

    @DeleteMapping("/eliminar-alumno/{id}")
    public boolean deletealumno(@PathVariable String id) {
        return alumnosService.deletealumno(id);
    }

    @GetMapping("/buscar-usuarioid/{usuarioId}")
    public ResponseEntity<ListAlumnoDto> buscarPorUsuarioId(@PathVariable String usuarioId) {
        try {
            ListAlumnoDto dto = alumnosService.buscarPorUsuarioId(usuarioId);
            return ResponseEntity.ok(dto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); 
        }
    }
}
