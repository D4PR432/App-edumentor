package com.materias.materias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.materias.materias.entity.Materias;
import com.materias.materias.repository.MateriasRepository;
import com.materias.materias.dto.MateriaSearchDto;
import com.materias.materias.dto.MateriasAddDto;
import com.materias.materias.dto.MateriasEditDto;
import com.materias.materias.dto.MateriasListDto;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MateriasService {

    @Autowired
    private MateriasRepository materiasRepository;

    // Historia de usuario Listar Materias - Adonai Lorenzo Nuñez
    public List<MateriasListDto> listarMaterias() {
        return materiasRepository.findAll()
                .stream()
                .map(materia -> {
                    MateriasListDto dto = new MateriasListDto();
                    dto.setId(materia.getId());
                    dto.setClave(materia.getClave());
                    dto.setNombre(materia.getNombre());
                    dto.setDescripcion(materia.getDescripcion());
                    dto.setActivo(materia.getActivo());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // Historia de usuario Agregar Materias - Jonathan Molina de Jesus
    public Materias agregarMateria(MateriasAddDto materiaDto) {
        Materias nuevaMateria = new Materias();
        nuevaMateria.setClave(materiaDto.getClave());
        nuevaMateria.setNombre(materiaDto.getNombre());
        nuevaMateria.setDescripcion(materiaDto.getDescripcion());
        nuevaMateria.setActivo(true);

        return materiasRepository.save(nuevaMateria);
    }

    // Historia de usuario Editar Materias - Erwin Javier Martinez Morales
    public Materias editarMateria(String id, MateriasEditDto materiaDto) {
        Materias materia = materiasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Materia no encontrada"));

        materia.setClave(materiaDto.getClave());
        materia.setNombre(materiaDto.getNombre());
        materia.setDescripcion(materiaDto.getDescripcion());

        return materiasRepository.save(materia);
    }

    // Historia de usuario Eliminar Materias (baja lógica) - Juan Antonio Garcia
    // Perez
    public boolean deleteMateria(String id) {
        return materiasRepository.findById(id)
                .map(materia -> {
                    materia.setActivo(!materia.getActivo());
                    materiasRepository.save(materia);
                    return true; // retorna true si se actualizó correctamente
                })
                .orElse(false); // retorna false si no se encontró la materia
    }

    public MateriaSearchDto findById(String id) {
        Materias materia = materiasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Materia no encontrada"));

        MateriaSearchDto dto = new MateriaSearchDto();
        dto.setId(materia.getId());
        dto.setNombre(materia.getNombre());

        return dto;
    }
}
