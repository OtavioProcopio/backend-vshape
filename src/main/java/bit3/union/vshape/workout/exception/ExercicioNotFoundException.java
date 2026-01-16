package bit3.union.vshape.workout.exception;

/**
 * Exceção lançada quando um exercício não é encontrado.
 */
public class ExercicioNotFoundException extends RuntimeException {
    public ExercicioNotFoundException(String message) {
        super(message);
    }
}
