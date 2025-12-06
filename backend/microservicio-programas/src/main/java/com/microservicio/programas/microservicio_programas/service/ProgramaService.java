package com.microservicio.programas.microservicio_programas.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservicio.programas.microservicio_programas.dto.ProgramaAddDto;
import com.microservicio.programas.microservicio_programas.dto.ProgramaEditDto;
import com.microservicio.programas.microservicio_programas.dto.ProgramaListDto;
import com.microservicio.programas.microservicio_programas.dto.ProgramaSearchDto;
import com.microservicio.programas.microservicio_programas.entity.Programas;
import com.microservicio.programas.microservicio_programas.repository.ProgramasRepository;

@Service
public class ProgramaService {

    @Autowired
    private ProgramasRepository programaRepository;

    // Listar Programas
    public List<ProgramaListDto> listarProgramas() {
        return programaRepository.findAll()
                .stream()
                .map(programa -> {
                    ProgramaListDto dto = new ProgramaListDto();
                    dto.setId(programa.getId());
                    dto.setNombre(programa.getNombre());
                    dto.setDescripcion(programa.getDescripcion());
                    dto.setClave(programa.getClave());
                    dto.setEstatus(programa.getEstatus());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // Editar Programa
    public Programas editarPrograma(String id, ProgramaEditDto dto) {
        Programas programa = programaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Programa no encontrado"));

        programa.setNombre(dto.getNombre());
        programa.setDescripcion(dto.getDescripcion());
        programa.setClave(dto.getClave());

        return programaRepository.save(programa);
    }

    // Agregar Programa
    public Programas agregarPrograma(ProgramaAddDto dto) {
        Programas programa = new Programas();
        programa.setNombre(dto.getNombre());
        programa.setDescripcion(dto.getDescripcion());
        programa.setClave(dto.getClave());
        programa.setEstatus(true);

        System.out.println("Programa agregado correctamente.");
        return programaRepository.save(programa);
    }

    // Eliminar/Desactivar Programa
    public boolean deletePrograma(String id) {
        return programaRepository.findById(id)
                .map(programa -> {
                    programa.setEstatus(!programa.getEstatus());
                    programaRepository.save(programa);
                    return true;
                })
                .orElse(false);
    }

    // Buscar por ID
    public ProgramaSearchDto findById(String id) {
        Programas programa = programaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Programa no encontrado"));

        ProgramaSearchDto dto = new ProgramaSearchDto();
        dto.setId(programa.getId());
        dto.setNombre(programa.getNombre());
        return dto;
    }
}