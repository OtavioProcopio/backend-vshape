package bit3.union.vshape.subscription.integration.pagseguro;

import bit3.union.vshape.subscription.dto.SubscriptionCheckoutResponse;
import bit3.union.vshape.user.domain.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.UUID;

/**
 * Cliente simplificado para integração com o PagSeguro.
 * Nesta fase do MVP realizamos apenas o fluxo de checkout e webhook básico.
 */
@Component
public class PagSeguroClient {

    private static final Logger LOGGER = LoggerFactory.getLogger(PagSeguroClient.class);
    
    private final WebClient webClient;
    private final String apiKey;
    private final String baseUrl;

    public PagSeguroClient(WebClient.Builder webClientBuilder,
                           @Value("${pagseguro.api-key:mock}") String apiKey,
                           @Value("${pagseguro.base-url:https://sandbox.api.pagseguro.com}") String baseUrl) {
        this.webClient = webClientBuilder
            .baseUrl(baseUrl)
            .build();
        this.apiKey = apiKey;
        this.baseUrl = baseUrl;
    }

    /**
     * Cria um checkout para upgrade do usuário.
     * Neste MVP retornamos dados simulados quando a API não estiver configurada.
     */
    public SubscriptionCheckoutResponse createCheckout(User user) {
        if ("mock".equalsIgnoreCase(apiKey)) {
            LOGGER.warn("PagSeguro API key não configurada. Retornando checkout simulado.");
            String reference = "SIMULATED-" + UUID.randomUUID();
            return new SubscriptionCheckoutResponse(
                baseUrl + "/checkout/mock/" + reference,
                reference,
                UUID.randomUUID().toString()
            );
        }

        // TODO: Implementar chamada real. MVP retorna simulado.
        return new SubscriptionCheckoutResponse(
            baseUrl + "/checkout/mock",
            UUID.randomUUID().toString(),
            UUID.randomUUID().toString()
        );
    }

    /**
     * Confirma o status de uma assinatura usando o chargeId vindo do webhook.
     */
    public PagSeguroChargeStatusResponse consultarPagamento(String chargeId) {
        if ("mock".equalsIgnoreCase(apiKey)) {
            return new PagSeguroChargeStatusResponse("PAID", Duration.ofDays(30));
        }

        // TODO: Implementar consulta real usando WebClient
        return new PagSeguroChargeStatusResponse("PAID", Duration.ofDays(30));
    }
}
