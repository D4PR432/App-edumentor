package com.microservicio.programas.microservicio_programas.controller;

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

import com.microservicio.programas.microservicio_programas.dto.ProgramaAddDto;
import com.microservicio.programas.microservicio_programas.dto.ProgramaEditDto;
import com.microservicio.programas.microservicio_programas.dto.ProgramaListDto;
import com.microservicio.programas.microservicio_programas.dto.ProgramaSearchDto;
import com.microservicio.programas.microservicio_programas.entity.Programas;
import com.microservicio.programas.microservicio_programas.service.ProgramaService;

@RestController
@RequestMapping("/api/programas")
public class ProgramaController {

    @Autowired
    private ProgramaService programaService;

    // Listar Programas
    @GetMapping("/listar-programas")
    public ResponseEntity<List<ProgramaListDto>> listarProgramas() {
        List<ProgramaListDto> programas = programaService.listarProgramas();
        return ResponseEntity.ok(programas);
    }

    // Editar Programa
    @PutMapping("/editar-programa/{id}")
    public ResponseEntity<Programas> editarPrograma(
            @PathVariable String id,
            @RequestBody ProgramaEditDto dto) {
        try {
            Programas programaActualizado = programaService.editarPrograma(id, dto);
            return ResponseEntity.ok(programaActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Agregar Programa
    @PostMapping("/agregar-programa")
    public ResponseEntity<Programas> agregarPrograma(@RequestBody ProgramaAddDto dto) {
        Programas programa = programaService.agregarPrograma(dto);
        return ResponseEntity.ok(programa);
    }

    // Eliminar/Desactivar Programa
    @DeleteMapping("/eliminar-programa/{id}")
    public ResponseEntity<Boolean> deletePrograma(@PathVariable String id) {
        boolean eliminado = programaService.deletePrograma(id);
        if (eliminado) {
            return ResponseEntity.ok(true);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Buscar Programa por ID
    @GetMapping("/buscar-programa/{id}")
    public ResponseEntity<ProgramaSearchDto> obtenerPrograma(@PathVariable String id) {
        try {
            ProgramaSearchDto dto = programaService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}