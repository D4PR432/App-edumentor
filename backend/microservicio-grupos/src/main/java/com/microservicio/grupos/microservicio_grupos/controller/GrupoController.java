package com.microservicio.grupos.microservicio_grupos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservicio.grupos.microservicio_grupos.dto.GrupoAddDto;
import com.microservicio.grupos.microservicio_grupos.dto.GrupoEditDto;
import com.microservicio.grupos.microservicio_grupos.dto.GrupoListDto;
import com.microservicio.grupos.microservicio_grupos.dto.GrupoSearchDto;
import com.microservicio.grupos.microservicio_grupos.entity.Grupos;
import com.microservicio.grupos.microservicio_grupos.service.GruposService;

@RestController
@RequestMapping("/api/grupos")
public class GrupoController {

    @Autowired
    private GruposService gruposService;

    // Historia de usuario: Listar Grupos
    @GetMapping("/listar-grupos")
    public ResponseEntity<List<GrupoListDto>> listarGrupos() {
        List<GrupoListDto> grupos = gruposService.listarGrupos();
        return ResponseEntity.ok(grupos);
    }

    // Editar Grupo
    @PutMapping("/editar-grupo/{id}")
    public ResponseEntity<Grupos> editarGrupo(
            @PathVariable String id,
            @RequestBody GrupoEditDto dto) {

        try {
            Grupos grupoActualizado = gruposService.editarGrupo(id, dto);
            return ResponseEntity.ok(grupoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Agregar Grupo
    @PostMapping("/agregar-grupo")
    public Grupos agregarGrupo(@RequestBody GrupoAddDto dto) {
        return gruposService.agregarGrupo(dto);
    }

    // Eliminar Grupo (baja lógica)
    @DeleteMapping("/eliminar-grupo/{id}")
    public boolean deleteGrupo(@PathVariable String id) {
        return gruposService.deleteGrupo(id);
    }

    // Buscar Grupo por ID
    @GetMapping("/buscar-grupo/{id}")
    public GrupoSearchDto obtenerGrupo(@PathVariable String id) {
        return gruposService.findById(id);
    }

}

/*
 * INSERT INTO t_grupos (nombre, clave, estatus, programa_Id) VALUES
 * ('Grupo A de Programación', 'PROG-A01', TRUE, 1),
 * ('Grupo B de Matemáticas', 'MAT-B02', TRUE, 1),
 * ('Grupo C de Bases de Datos', 'BD-C03', TRUE, 2);
 */
