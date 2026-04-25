package cafe.com.usuario.entity;

import cafe.com.usuario.enums.RolEnum;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "roles")
@Data
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Guarda el rol como texto (ROLE_USER, ROLE_ADMIN)
    @Enumerated(EnumType.STRING)
    @Column(unique = true, nullable = false)
    private RolEnum nombre;
}