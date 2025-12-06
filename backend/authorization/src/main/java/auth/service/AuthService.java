package auth.service;

import auth.client.UserClient;
import auth.dto.RegisterRequest;
import auth.dto.UsuarioResponse;
import auth.entity.AuthUser;
import auth.repository.AuthUserRepository;
import auth.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthUserRepository repository;
    private final PasswordEncoder encoder;
    private final UserClient userClient;
    private final JwtUtil jwt;

    
    public String register(RegisterRequest req) {

        // Encriptar la contraseña
        String passwordEncriptada = encoder.encode(req.getPassword());

        // Guardar usuario AUTH (credenciales)
        AuthUser authUser = new AuthUser();
        authUser.setEmail(req.getEmail());
        authUser.setRol(req.getRol());
        authUser.setPassword(passwordEncriptada);
        repository.save(authUser);

        // Crear usuario en microservicio usuarios con contraseña encriptada
        req.setPassword(passwordEncriptada);
        userClient.createUser(req);

        return "Usuario registrado correctamente";
    }

    public String login(String email, String password) {

        UsuarioResponse user = userClient.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        if (user.getRol() == null) {
            throw new RuntimeException("Rol no asignado");
        }
        return jwt.generateToken(user.getEmail(), user.getRol(), user.getId());
        
    }

}
