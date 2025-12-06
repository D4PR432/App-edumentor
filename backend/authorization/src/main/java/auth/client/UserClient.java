package auth.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import auth.dto.RegisterRequest;
import auth.dto.UsuarioResponse;
import auth.dto.UsuariosByIdDto;

@FeignClient(name = "microservicio-usuarios")
public interface UserClient {
    @PostMapping("/api/usuarios/registrar-usuario")
    void createUser(@RequestBody RegisterRequest request);

    @GetMapping("/api/usuarios/by-email/{email}")
    UsuarioResponse findByEmail(@PathVariable("email") String email);

    @GetMapping("/api/usuarios/buscar-usuario/{id}")
    UsuariosByIdDto findById(@PathVariable("id") String id);
}
