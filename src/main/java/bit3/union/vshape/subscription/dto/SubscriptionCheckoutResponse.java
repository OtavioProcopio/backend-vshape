package bit3.union.vshape.subscription.dto;

/**
 * DTO retornado ao criar um checkout no PagSeguro.
 */
public record SubscriptionCheckoutResponse(
    String checkoutUrl,
    String reference,
    String chargeId
) {
}
