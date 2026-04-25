package cafe.com.usuario.service.impl;

import cafe.com.usuario.dto.UsuarioDTO;
import cafe.com.usuario.entity.Usuario;
import cafe.com.usuario.entity.Rol;
import cafe.com.usuario.enums.RolEnum;
import cafe.com.usuario.mapper.UsuarioMapper;
import cafe.com.usuario.repository.RolRepository;
import cafe.com.usuario.repository.UsuarioRepository;
import cafe.com.usuario.service.UsuarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // CREAR USUARIO
    @Override
    public UsuarioDTO crearUsuario(String username, String password, List<String> roles) {

        Set<Rol> rolesEntity = roles.stream()
                .map(nombre -> {
                    RolEnum rolEnum = RolEnum.valueOf(nombre);
                    return rolRepository.findByNombre(rolEnum)
                            .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + nombre));
                })
                .collect(Collectors.toSet());

        Usuario usuario = new Usuario();
        usuario.setUsername(username);
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setRoles(rolesEntity);

        return UsuarioMapper.toDTO(usuarioRepository.save(usuario));
    }

    // LISTAR
    @Override
    public List<UsuarioDTO> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioMapper::toDTO)
                .collect(Collectors.toList());
    }

    //BUSCAR POR ID
    @Override
    public UsuarioDTO buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

        return UsuarioMapper.toDTO(usuario);
    }

    // ACTUALIZAR
    @Override
    public UsuarioDTO actualizar(Long id, String username, List<String> roles) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

        usuario.setUsername(username);

        Set<Rol> rolesEntity = roles.stream()
                .map(nombre -> {
                    RolEnum rolEnum = RolEnum.valueOf(nombre);
                    return rolRepository.findByNombre(rolEnum)
                            .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + nombre));
                })
                .collect(Collectors.toSet());

        usuario.setRoles(rolesEntity);

        return UsuarioMapper.toDTO(usuarioRepository.save(usuario));
    }

    // ELIMINAR
    @Override
    public void eliminar(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario no existe con ID: " + id);
        }
        usuarioRepository.deleteById(id);
    }
}