package cafe.com.usuario.controller;

import cafe.com.usuario.dto.*;
import cafe.com.usuario.service.UsuarioService;
import cafe.com.usuario.security.JwtService;

import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    // 🔹 Servicio de usuarios (registro, lógica de negocio)
    private final UsuarioService service;

    // 🔹 Manager de autenticación de Spring Security
    // 👉 valida username y password automáticamente
    private final AuthenticationManager authManager;

    // 🔹 Servicio JWT (genera y valida tokens)
    private final JwtService jwtService;

    // 🔹 Constructor (inyección de dependencias)
    public AuthController(UsuarioService service,
                          AuthenticationManager authManager,
                          JwtService jwtService) {
        this.service = service;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    // =========================================================
    // 🔐 1. REGISTRO DE USUARIO (SIN TOKEN)
    // =========================================================
    @PostMapping("/register")
    public UsuarioDTO register(@RequestBody UsuarioRequest request) {

        // 👉 Se llama al service para crear usuario en BD
        return service.crearUsuario(
                request.getUsername(),
                request.getPassword(),
                request.getRoles()
        );
    }

    // =========================================================
    // 🔐 2. LOGIN (GENERA TOKEN JWT)
    // =========================================================
    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        // 🔥 1. Spring valida usuario y contraseña automáticamente
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // 🔥 2. Si es correcto → generamos token JWT
        String token = jwtService.generateToken(request.getUsername());

        // 🔥 3. Respondemos con mensaje + token
        return new AuthResponse(
                "Login exitoso",
                token
        );
    }
}