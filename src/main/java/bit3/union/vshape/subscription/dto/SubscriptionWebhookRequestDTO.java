package bit3.union.vshape.subscription.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Payload recebido via webhook do PagSeguro.
 */
public record SubscriptionWebhookRequestDTO(
    @NotBlank String chargeId,
    @NotBlank String status
) {
}
