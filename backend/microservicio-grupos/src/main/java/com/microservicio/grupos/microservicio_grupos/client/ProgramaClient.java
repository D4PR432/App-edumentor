package com.microservicio.grupos.microservicio_grupos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.microservicio.grupos.microservicio_grupos.dto.ProgramaDto;

@FeignClient(name = "microservicio-programas", url = "http://localhost:8106/api/programas")
public interface ProgramaClient {
    @GetMapping("/buscar-programa/{id}")
    ProgramaDto getProgramaById(@PathVariable String id);
}
