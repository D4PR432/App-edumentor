package com.microservicio.alumnos.microservicio_alumnos.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.microservicio.alumnos.microservicio_alumnos.dto.GrupoDto;

@FeignClient(name = "microservicio-grupos", url = "http://localhost:8105/api/grupos")
public interface GrupoClient {
    @GetMapping("/buscar-grupo/{id}")
    GrupoDto getGrupoById(@PathVariable String id);

    @GetMapping("/listar-grupos")
    List<GrupoDto> listarGrupos();
}
