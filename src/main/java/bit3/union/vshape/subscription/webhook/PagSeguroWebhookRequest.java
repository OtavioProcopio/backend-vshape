package bit3.union.vshape.subscription.webhook;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Payload recebido do PagSeguro.
 */
public record PagSeguroWebhookRequest(
    @NotBlank
    String chargeId,

    @NotNull
    String status
) {
}
