package cafe.com.usuario.config;

import cafe.com.usuario.entity.Rol;
import cafe.com.usuario.enums.RolEnum;
import cafe.com.usuario.repository.RolRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RolRepository rolRepository;

    public DataInitializer(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public void run(String... args) {

        // 🔥 Crear ROLE_ADMIN si no existe
        if (rolRepository.findAll().stream()
                .noneMatch(r -> r.getNombre() == RolEnum.ROLE_ADMIN)) {

            Rol admin = new Rol();
            admin.setNombre(RolEnum.ROLE_ADMIN);
            rolRepository.save(admin);
        }

        // 🔥 Crear ROLE_USER si no existe
        if (rolRepository.findAll().stream()
                .noneMatch(r -> r.getNombre() == RolEnum.ROLE_USER)) {

            Rol user = new Rol();
            user.setNombre(RolEnum.ROLE_USER);
            rolRepository.save(user);
        }

        System.out.println("✔ Roles inicializados correctamente");
    }
}