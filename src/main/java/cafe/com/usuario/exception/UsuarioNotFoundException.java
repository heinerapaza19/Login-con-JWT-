package cafe.com.usuario.exception;

public class UsuarioNotFoundException extends RuntimeException {
    public UsuarioNotFoundException(String msg) {
        super(msg);
    }
}