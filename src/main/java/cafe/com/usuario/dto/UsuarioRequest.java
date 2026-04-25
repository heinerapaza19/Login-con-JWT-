package cafe.com.usuario.dto;

import lombok.Data;
import java.util.List;

@Data
public class UsuarioRequest {

    private String username;
    private String password;
    private List<String> roles;
}