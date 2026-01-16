package bit3.union.vshape.subscription.dto;

import bit3.union.vshape.subscription.domain.SubscriptionStatus;
import bit3.union.vshape.subscription.domain.SubscriptionType;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO de resposta com dados da assinatura.
 */
public record SubscriptionResponseDTO(
    UUID id,
    SubscriptionType tipo,
    SubscriptionStatus status,
    LocalDateTime iniciadaEm,
    LocalDateTime terminaEm,
    LocalDateTime criadaEm,
    boolean ativa,
    String checkoutUrl,
    String providerReference,
    String paymentProvider
) {
}
