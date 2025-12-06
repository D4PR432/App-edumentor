package com.microservicio.profesores.microservicio_profesores.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.microservicio.profesores.microservicio_profesores.dto.ProfesorAddDto;
import com.microservicio.profesores.microservicio_profesores.dto.ProfesorEditDto;
import com.microservicio.profesores.microservicio_profesores.dto.ProfesorListDto;
import com.microservicio.profesores.microservicio_profesores.dto.ProfesorSearchDto;
import com.microservicio.profesores.microservicio_profesores.entity.Profesores;
import com.microservicio.profesores.microservicio_profesores.service.ProfesoresService;

@RestController
@RequestMapping("/api/profesores")
public class ProfesoresController {

    @Autowired
    private ProfesoresService profesoresService;

    // Historia de usuario: Listar Profesores
    @GetMapping("/listar-profesores")
    public ResponseEntity<List<ProfesorListDto>> listarProfesores() {
        List<ProfesorListDto> profesores = profesoresService.listarProfesores();
        return ResponseEntity.ok(profesores);
    }

    // Editar Profesor
    @PutMapping("/editar-profesor/{id}")
    public ResponseEntity<Profesores> editarProfesor(@PathVariable String id, @RequestBody ProfesorEditDto dto) {
        try {
            Profesores profesorUpdate = profesoresService.editarProfesor(id, dto);
            return ResponseEntity.ok(profesorUpdate);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Agregar Profesor
    @PostMapping("/agregar-profesor")
    public Profesores agregarProfesor(@RequestBody ProfesorAddDto dto) {
        return profesoresService.agregarProfesor(dto);
    }

    // Eliminar Profesor (baja lógica)
    @DeleteMapping("/eliminar-profesor/{id}")
    public boolean deleteProfesor(@PathVariable String id) {
        return profesoresService.deleteProfesor(id);
    }

    @GetMapping("/buscar-profesor/{id}")
    public ProfesorSearchDto obtenerProfesor(@PathVariable String id) {
        return profesoresService.findById(id);
    }
}

/*
INSERT INTO t_profesores (nombre, materia_id, estatus)
VALUES ('Juan Pérez', 1, TRUE);
INSERT INTO t_profesores (nombre, materia_id, estatus)
VALUES ('Adonai Pérez', 1, TRUE);
*/