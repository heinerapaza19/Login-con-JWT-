package cafe.com.usuario.repository;

import cafe.com.usuario.entity.Rol;
import cafe.com.usuario.enums.RolEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol, Long> {

    Optional<Rol> findByNombre(RolEnum nombre);
}