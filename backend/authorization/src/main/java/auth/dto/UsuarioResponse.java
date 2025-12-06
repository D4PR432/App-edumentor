package auth.dto;

import lombok.Data;

@Data
public class UsuarioResponse {
    private String id;
    private String email;
    private String password;
    private String rol;
}
