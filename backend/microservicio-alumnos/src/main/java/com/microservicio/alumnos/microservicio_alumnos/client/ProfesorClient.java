package com.microservicio.alumnos.microservicio_alumnos.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.microservicio.alumnos.microservicio_alumnos.dto.ProfesorDto;

@FeignClient(name = "microservicio-profesores", url = "http://localhost:8104/api/profesores")
public interface ProfesorClient {
    @GetMapping("/buscar-profesor/{id}")
    ProfesorDto getProfesorById(@PathVariable String id);
    
    @GetMapping("/listar-profesores")
    List<ProfesorDto> listarprofesores();
}