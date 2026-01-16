package bit3.union.vshape.diet.exception;

/**
 * Exceção lançada quando uma dieta não é encontrada.
 */
public class DietaNotFoundException extends RuntimeException {
    public DietaNotFoundException(String message) {
        super(message);
    }
}
