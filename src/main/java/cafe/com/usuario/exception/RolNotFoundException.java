package cafe.com.usuario.exception;

public class RolNotFoundException extends RuntimeException {
    public RolNotFoundException(String msg) {
        super(msg);
    }
}