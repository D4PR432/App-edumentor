package auth.dto;

import lombok.Data;


@Data
public class RegisterRequest {
    private String matricula;
    private String nom;
    private String rol;
    private String email;
    private int estatus;
    private String password;
}
