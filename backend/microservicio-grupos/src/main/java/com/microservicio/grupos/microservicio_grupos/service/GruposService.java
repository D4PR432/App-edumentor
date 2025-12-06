package com.microservicio.grupos.microservicio_grupos.service;

import java.util.List;
import java.util.stream.Collectors; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservicio.grupos.microservicio_grupos.client.ProgramaClient;
import com.microservicio.grupos.microservicio_grupos.dto.GrupoAddDto;
import com.microservicio.grupos.microservicio_grupos.dto.GrupoEditDto;
import com.microservicio.grupos.microservicio_grupos.dto.GrupoListDto;
import com.microservicio.grupos.microservicio_grupos.dto.GrupoSearchDto;
import com.microservicio.grupos.microservicio_grupos.dto.ProgramaDto;
import com.microservicio.grupos.microservicio_grupos.entity.Grupos;
import com.microservicio.grupos.microservicio_grupos.repository.GruposRepository;

@Service
public class GruposService {
    @Autowired
    private GruposRepository gruposRepository;

    @Autowired
    private ProgramaClient programaClient;

    // Historia de usuario: Listar Grupos
    public List<GrupoListDto> listarGrupos() {
        return gruposRepository.findAll()
                .stream()
                .map(grupo -> {
                    GrupoListDto dto = new GrupoListDto();
                    dto.setId(grupo.getId());
                    dto.setNombre(grupo.getNombre());
                    dto.setClave(grupo.getClave());
                    dto.setProgramaId(grupo.getProgramaId());
                    dto.setEstatus(grupo.getEstatus());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // Editar Grupo
    public Grupos editarGrupo(String id, GrupoEditDto dto) {
        Grupos grupo = gruposRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grupo no encontrado"));

        grupo.setNombre(dto.getNombre());
        grupo.setClave(dto.getClave());

        return gruposRepository.save(grupo);
    }

    // Agregar Grupo
    public Grupos agregarGrupo(GrupoAddDto dto) {
        ProgramaDto programa = programaClient.getProgramaById(dto.getProgramaId());

        if (programa == null) {
            throw new RuntimeException("El programa no existe en el microservicio de Programas");
        }

        Grupos grupo = new Grupos();
        grupo.setNombre(dto.getNombre());
        grupo.setClave(dto.getClave());
        grupo.setProgramaId(dto.getProgramaId());
        grupo.setEstatus(true);

        System.out.println("Grupo agregado correctamente.");

        return gruposRepository.save(grupo);
    }

    // Eliminar Grupo (baja lógica)
    public boolean deleteGrupo(String id) {
        return gruposRepository.findById(id)
                .map(grupo -> {
                    grupo.setEstatus(!grupo.getEstatus());
                    gruposRepository.save(grupo);
                    return true;
                })
                .orElse(false);
    }

    public GrupoSearchDto findById(String id) {
        Grupos grupo = gruposRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grupo no encontrado"));

        GrupoSearchDto dto = new GrupoSearchDto();
        dto.setId(grupo.getId());
        dto.setNombre(grupo.getNombre());

        return dto;
    }
}
