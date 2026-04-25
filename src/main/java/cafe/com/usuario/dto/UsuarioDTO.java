package cafe.com.usuario.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data // Lombok generará automáticamente los getters, setters, y el constructor
@AllArgsConstructor  // Lombok generará un constructor con todos los parámetros
public class UsuarioDTO {
    private String username;
    private List<String> roles;
}