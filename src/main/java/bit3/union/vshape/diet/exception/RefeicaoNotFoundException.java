package bit3.union.vshape.diet.exception;

/**
 * Exceção lançada quando uma refeição não é encontrada.
 */
public class RefeicaoNotFoundException extends RuntimeException {

    public RefeicaoNotFoundException(String message) {
        super(message);
    }
}
