package auth.security;

import auth.client.UserClient;
import auth.dto.UsuarioResponse;
import auth.repository.AuthUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthUserDetailsService implements UserDetailsService {

    private final AuthUserRepository repository;
    private final UserClient userClient;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Intentar obtener usuario desde microservicio-usuarios
        try {
            UsuarioResponse u = userClient.findByEmail(username);
            if (u != null) {
                return User.withUsername(u.getEmail())
                        .password(u.getPassword())
                        .roles(u.getRol())
                        .build();
            }
        } catch (Exception ignored) {
            // Si falla el cliente remoto, fallback a repositorio local
        }

        return repository.findByEmail(username)
                .map(u -> User.withUsername(u.getEmail())
                        .password(u.getPassword())
                        .roles(u.getRol())
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("No existe: " + username));
    }
}
