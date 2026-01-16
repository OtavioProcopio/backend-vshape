package bit3.union.vshape.subscription.mapper;

import bit3.union.vshape.subscription.domain.Subscription;
import bit3.union.vshape.subscription.dto.SubscriptionResponseDTO;

/**
 * Mapper responsável por converter entidades de Subscription em DTOs.
 */
public class SubscriptionMapper {

    private SubscriptionMapper() {
        // Utility class
    }

    /**
     * Converte Subscription em SubscriptionResponseDTO.
     *
     * @param subscription entidade Subscription
     * @return SubscriptionResponseDTO
     */
    public static SubscriptionResponseDTO toResponseDTO(Subscription subscription) {
        return new SubscriptionResponseDTO(
            subscription.getId(),
            subscription.getTipo(),
            subscription.getStatus(),
            subscription.getIniciadaEm(),
            subscription.getTerminaEm(),
            subscription.getCriadaEm(),
            subscription.estaAtivaEValida(),
            subscription.getCheckoutUrl(),
            subscription.getProviderReference(),
            subscription.getPaymentProvider()
        );
    }
}
