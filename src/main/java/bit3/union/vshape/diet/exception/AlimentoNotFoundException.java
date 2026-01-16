package bit3.union.vshape.diet.exception;

import java.util.UUID;

/**
 * Exceção lançada quando um alimento não é encontrado.
 */
public class AlimentoNotFoundException extends RuntimeException {

    public AlimentoNotFoundException(UUID id) {
        super("Alimento com ID " + id + " não encontrado");
    }

    public AlimentoNotFoundException(String message) {
        super(message);
    }
}
