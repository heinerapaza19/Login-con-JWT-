package cafe.com.usuario.mapper;

import cafe.com.usuario.dto.UsuarioDTO;
import cafe.com.usuario.entity.Usuario;

import java.util.stream.Collectors;

public class UsuarioMapper {

    public static UsuarioDTO toDTO(Usuario usuario) {
        return new UsuarioDTO(
                usuario.getUsername(),
                usuario.getRoles()
                        .stream()
                        .map(rol -> rol.getNombre().name())
                        .collect(Collectors.toList())
        );
    }
}