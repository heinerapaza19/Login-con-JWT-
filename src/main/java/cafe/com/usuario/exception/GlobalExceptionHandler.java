package cafe.com.usuario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Usuario no encontrado
    @ExceptionHandler(UsuarioNotFoundException.class)
    public ResponseEntity<ErrorResponse> usuario(UsuarioNotFoundException ex) {
        return build(HttpStatus.NOT_FOUND, "Usuario no encontrado", ex.getMessage());
    }

    // Rol no encontrado
    @ExceptionHandler(RolNotFoundException.class)
    public ResponseEntity<ErrorResponse> rol(RolNotFoundException ex) {
        return build(HttpStatus.NOT_FOUND, "Rol no encontrado", ex.getMessage());
    }

    // Bad request
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> bad(BadRequestException ex) {
        return build(HttpStatus.BAD_REQUEST, "Solicitud incorrecta", ex.getMessage());
    }

    // Login incorrecto
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> login(BadCredentialsException ex) {
        return build(HttpStatus.UNAUTHORIZED, "Credenciales inválidas", "Usuario o contraseña incorrectos");
    }

    // Error general
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> general(Exception ex) {
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno", ex.getMessage());
    }

    // helper
    private ResponseEntity<ErrorResponse> build(HttpStatus status, String error, String message) {
        return new ResponseEntity<>(
                new ErrorResponse(
                        status.value(),
                        error,
                        message,
                        LocalDateTime.now()
                ),
                status
        );
    }
}