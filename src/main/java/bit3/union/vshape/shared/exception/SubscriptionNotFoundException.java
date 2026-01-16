package bit3.union.vshape.shared.exception;

import java.util.UUID;

public class SubscriptionNotFoundException extends RuntimeException {
    
    public SubscriptionNotFoundException(UUID id) {
        super("Assinatura com ID '" + id + "' não encontrada");
    }

    public SubscriptionNotFoundException(String message) {
        super(message);
    }
}
