package com.microservicio.alumnos.microservicio_alumnos.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.microservicio.alumnos.microservicio_alumnos.dto.MateriaDto;

@FeignClient(name = "materias", url = "http://localhost:8101/api/materias")
public interface MateriasClient {
    @GetMapping("/buscar-materia/{id}")
    MateriaDto getMateriaById(@PathVariable String id); 
    
    @GetMapping("/listar-materias")
    List<MateriaDto> listarGrupos();
}
