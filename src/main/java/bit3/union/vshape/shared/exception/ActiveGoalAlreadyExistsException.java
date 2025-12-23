package bit3.union.vshape.shared.exception;

public class ActiveGoalAlreadyExistsException extends RuntimeException {
    
    public ActiveGoalAlreadyExistsException() {
        super("Usuário já possui um objetivo ativo. Desative o objetivo atual antes de ativar outro.");
    }
}
