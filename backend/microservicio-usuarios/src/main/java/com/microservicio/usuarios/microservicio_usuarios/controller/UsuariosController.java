package com.microservicio.usuarios.microservicio_usuarios.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservicio.usuarios.microservicio_usuarios.dto.UsuarioResponse;
import com.microservicio.usuarios.microservicio_usuarios.dto.UsuariosAddDto;
import com.microservicio.usuarios.microservicio_usuarios.dto.UsuariosEditDto;
import com.microservicio.usuarios.microservicio_usuarios.dto.UsuariosByIdDto;
import com.microservicio.usuarios.microservicio_usuarios.entity.Usuarios;
import com.microservicio.usuarios.microservicio_usuarios.service.UsuariosService;
import com.microservicio.usuarios.microservicio_usuarios.dto.UsuariosListDto;
import com.microservicio.usuarios.microservicio_usuarios.dto.UsuariosRegisterDto;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuariosController {

    @Autowired
    private UsuariosService usuariosService;

    // Historia de usuario Listar usuarios - Jonathan Molina De Jesús
    @GetMapping("/listar-usuarios")
    public ResponseEntity<List<UsuariosListDto>> listarUsuarios() {
        List<UsuariosListDto> usuarios = usuariosService.listarUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping("/agregar")
    public Usuarios agregarUsuario(@RequestBody UsuariosAddDto dto) {
        return usuariosService.agregarUsuario(dto);
    }

    @PostMapping("/registrar-usuario")
    public Usuarios registrarUsuarios(@RequestBody UsuariosRegisterDto dto) {
        return usuariosService.registrarUsuarios(dto);
    }

    // Editar Usuario - Adonai Lorenzo BMB
    @PutMapping("/editar/{id}")
    public ResponseEntity<Usuarios> editarUsuario(@PathVariable String id, @RequestBody UsuariosEditDto dto) {
        try {
            Usuarios userUpdate = usuariosService.editarUsuario(id, dto);
            return ResponseEntity.ok(userUpdate);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Historia de usuario Eliminar Usuario - Erwin Javier Martinez Morales
    @DeleteMapping("/eliminar-usuario/{id}")
    public boolean deleteUsuarios(@PathVariable String id) {
        return usuariosService.deleteUsuarios(id);
    }

    @GetMapping("/by-email/{email}")
    public ResponseEntity<UsuarioResponse> getByEmail(@PathVariable("email") String email) {
        Usuarios usuario = usuariosService.buscarPorEmail(email);

        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }

        UsuarioResponse response = new UsuarioResponse(
                usuario.getId(),
                usuario.getEmail(),
                usuario.getPassword(),
                usuario.getRol());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/buscar-usuario/{id}")
    public ResponseEntity<UsuariosByIdDto> getById(@PathVariable("id") String id) {
        UsuariosByIdDto dto = usuariosService.buscarPorId(id);

        if (dto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(dto);
    }

}
