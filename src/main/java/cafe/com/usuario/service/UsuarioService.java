package cafe.com.usuario.service;

import cafe.com.usuario.dto.UsuarioDTO;

import java.util.List;

public interface UsuarioService {

    UsuarioDTO crearUsuario(String username, String password, List<String> roles);

    List<UsuarioDTO> listarUsuarios();

    UsuarioDTO buscarPorId(Long id);

    UsuarioDTO actualizar(Long id, String username, List<String> roles);

    void eliminar(Long id);
}