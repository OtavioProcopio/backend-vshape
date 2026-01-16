package bit3.union.vshape.subscription.integration.pagseguro;

import java.time.Duration;

/**
 * Resposta simplificada ao consultar o status de uma cobrança no PagSeguro.
 */
public record PagSeguroChargeStatusResponse(
    String status,
    Duration validity
) {
}
