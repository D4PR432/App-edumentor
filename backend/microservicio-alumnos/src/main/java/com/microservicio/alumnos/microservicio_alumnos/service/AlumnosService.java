package com.microservicio.alumnos.microservicio_alumnos.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservicio.alumnos.microservicio_alumnos.client.GrupoClient;
import com.microservicio.alumnos.microservicio_alumnos.client.MateriasClient;
import com.microservicio.alumnos.microservicio_alumnos.client.ProfesorClient;
import com.microservicio.alumnos.microservicio_alumnos.dto.AlumnosAddDto;
import com.microservicio.alumnos.microservicio_alumnos.dto.AlumnosEditDto;
import com.microservicio.alumnos.microservicio_alumnos.dto.AlumnosListDto;
import com.microservicio.alumnos.microservicio_alumnos.dto.GrupoDto;
import com.microservicio.alumnos.microservicio_alumnos.dto.ListAlumnoDto;
import com.microservicio.alumnos.microservicio_alumnos.dto.MateriaDto;
import com.microservicio.alumnos.microservicio_alumnos.dto.ProfesorDto;
import com.microservicio.alumnos.microservicio_alumnos.entity.Alumnos;
import com.microservicio.alumnos.microservicio_alumnos.repository.AlumnosRepository;

@Service
public class AlumnosService {
    @Autowired
    private AlumnosRepository alumnosRepository;

    @Autowired
    private MateriasClient materiasClient;

    @Autowired
    private ProfesorClient profesorClient;

    @Autowired
    private GrupoClient grupoClient;

    // Historia de usuario Listar Alumnos
    public List<AlumnosListDto> listarAlumnos() {
        return alumnosRepository.findAll()
                .stream()
                .map(alumno -> {
                    AlumnosListDto dto = new AlumnosListDto();
                    dto.setId(alumno.getId());
                    dto.setNombre(alumno.getNombre());
                    dto.setTema(alumno.getTema());
                    dto.setMateriaId(alumno.getMateriaId());
                    dto.setGrupoId(alumno.getGrupoId());
                    dto.setProfesorId(alumno.getProfesorId());
                    dto.setEstatus(alumno.getEstatus());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public Alumnos editarAlumno(String id, AlumnosEditDto dto) {
        Alumnos alumno = alumnosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        alumno.setNombre(dto.getNombre());
        alumno.setTema(dto.getTema());

        return alumnosRepository.save(alumno);
    }

    public Alumnos solicitarAsesoria(AlumnosAddDto dto) {
        // Llamamos al microservicio de Materias
        MateriaDto materia = materiasClient.getMateriaById(dto.getMateriaId());
        ProfesorDto profesor = profesorClient.getProfesorById(dto.getProfesorId());
        GrupoDto grupo = grupoClient.getGrupoById(dto.getGrupoId());

        if (materia == null || grupo == null || profesor == null) {
            throw new RuntimeException("El Grupo, Materia o Profesor no existen");
        }

        Alumnos alumno = new Alumnos();
        alumno.setNombre(dto.getNombre());
        alumno.setMatricula(dto.getMatricula());
        alumno.setTema(dto.getTema());
        alumno.setMateriaId(dto.getMateriaId());
        alumno.setProfesorId(dto.getProfesorId());
        alumno.setGrupoId(dto.getGrupoId());
        alumno.setUsuarioId(dto.getUsuarioId());
        alumno.setEstatus(true);
        System.out.println("Asesoria solicitada exitosamente.");
        return alumnosRepository.save(alumno);
    }

    public boolean deletealumno(String id) {
        return alumnosRepository.findById(id)
                .map(alumno -> {
                    alumno.setEstatus(!alumno.getEstatus());
                    alumnosRepository.save(alumno);
                    return true; // retorna true si se actualizó correctamente
                })
                .orElse(false); // retorna false si no se encontró la materia
    }

    public ListAlumnoDto buscarPorUsuarioId(String usuarioId) {
        System.out.println("📌 usuarioId recibido en service: " + usuarioId);

        Alumnos alumno = alumnosRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado"));

        return new ListAlumnoDto(alumno);
    }
}
