package auth.dto;

import lombok.Data;

@Data
public class UsuariosByIdDto {
    private String id;
    private String matricula;
    private String nombre;
    private String email;
    private String rol;
    private Boolean estatus;
    
}
