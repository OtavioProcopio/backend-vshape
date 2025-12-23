package bit3.union.vshape.shared.exception;

public class UserAlreadyExistsException extends RuntimeException {
    
    public UserAlreadyExistsException(String email) {
        super("Usuário com email '" + email + "' já existe");
    }
}
