package cafe.com.usuario.repository;

import cafe.com.usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Método para encontrar un Usuario por su username
    Optional<Usuario> findByUsername(String username);
}