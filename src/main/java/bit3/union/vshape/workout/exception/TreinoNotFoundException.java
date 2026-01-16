package bit3.union.vshape.workout.exception;

/**
 * Exceção lançada quando um treino não é encontrado.
 */
public class TreinoNotFoundException extends RuntimeException {
    public TreinoNotFoundException(String message) {
        super(message);
    }
}
