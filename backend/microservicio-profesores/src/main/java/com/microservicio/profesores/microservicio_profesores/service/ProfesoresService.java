package com.microservicio.profesores.microservicio_profesores.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservicio.profesores.microservicio_profesores.dto.ProfesorAddDto;
import com.microservicio.profesores.microservicio_profesores.dto.ProfesorEditDto;
import com.microservicio.profesores.microservicio_profesores.dto.ProfesorListDto;
import com.microservicio.profesores.microservicio_profesores.dto.ProfesorSearchDto;
import com.microservicio.profesores.microservicio_profesores.entity.Profesores;
import com.microservicio.profesores.microservicio_profesores.repository.ProfesoresRepository;

@Service
public class ProfesoresService {

    @Autowired
    private ProfesoresRepository profesoresRepository;

    // Historia de usuario: Listar Profesores
    public List<ProfesorListDto> listarProfesores() {
        return profesoresRepository.findAll()
                .stream()
                .map(profesor -> {
                    ProfesorListDto dto = new ProfesorListDto();
                    dto.setId(profesor.getId());
                    dto.setNombre(profesor.getNombre());
                    dto.setEstatus(profesor.getEstatus());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // Editar Profesor
    public Profesores editarProfesor(String id, ProfesorEditDto dto) {
        Profesores profesor = profesoresRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));

        profesor.setNombre(dto.getNombre());

        return profesoresRepository.save(profesor);
    }

    // Agregar Profesor
    public Profesores agregarProfesor(ProfesorAddDto dto) {

        Profesores profesor = new Profesores();
        profesor.setNombre(dto.getNombre());
        profesor.setEstatus(true);

        System.out.println("Profesor agregado correctamente.");

        return profesoresRepository.save(profesor);
    }

    // Eliminar Profesor (baja lógica)
    public boolean deleteProfesor(String id) {
        return profesoresRepository.findById(id)
                .map(profesor -> {
                    profesor.setEstatus(!profesor.getEstatus());
                    profesoresRepository.save(profesor);
                    return true;
                })
                .orElse(false);
    }

    public ProfesorSearchDto findById(String id) {
        Profesores profesor = profesoresRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrada"));

        ProfesorSearchDto dto = new ProfesorSearchDto();
        dto.setId(profesor.getId());
        dto.setNombre(profesor.getNombre());

        return dto;
    }

}
