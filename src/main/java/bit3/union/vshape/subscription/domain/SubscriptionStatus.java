package bit3.union.vshape.subscription.domain;

/**
 * Status possíveis de uma assinatura.
 */
public enum SubscriptionStatus {
    ACTIVE,
    INACTIVE,
    CANCELED,
    EXPIRED,
    PENDING_PAYMENT,
    FAILED
}
