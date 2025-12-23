package bit3.union.vshape.shared.exception;

import java.util.UUID;

public class UserGoalNotFoundException extends RuntimeException {
    
    public UserGoalNotFoundException(UUID goalId) {
        super("Objetivo com ID '" + goalId + "' não encontrado");
    }
}
