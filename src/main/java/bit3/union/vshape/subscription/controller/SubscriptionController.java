package bit3.union.vshape.subscription.controller;

import bit3.union.vshape.auth.security.AuthenticatedUser;
import bit3.union.vshape.subscription.dto.SubscriptionResponseDTO;
import bit3.union.vshape.subscription.dto.SubscriptionWebhookRequestDTO;
import bit3.union.vshape.subscription.service.SubscriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * Controller REST responsável por gerenciar assinaturas de usuários.
 */
@RestController
@RequestMapping("/api/subscriptions")
@Tag(name = "Subscription", description = "Gerenciamento de assinaturas de usuários")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    /**
     * Cria uma assinatura PREMIUM para o usuário autenticado.
     * Cancela qualquer assinatura ativa existente.
     *
     * @param userId ID do usuário autenticado (extraído do token JWT)
     * @return SubscriptionResponseDTO com dados da assinatura criada
     */
    @PostMapping("/premium")
    @Operation(summary = "Criar assinatura PREMIUM", description = "Cria uma assinatura PREMIUM para o usuário autenticado. Cancela assinaturas ativas anteriores.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Assinatura criada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<SubscriptionResponseDTO> createPremiumSubscription(
            @AuthenticationPrincipal AuthenticatedUser currentUser) {
        SubscriptionResponseDTO subscription = subscriptionService.createPremiumSubscription(userId(currentUser));
        return ResponseEntity.status(HttpStatus.CREATED).body(subscription);
    }

    /**
     * Retorna a assinatura atual do usuário autenticado.
     *
     * @param userId ID do usuário autenticado (extraído do token JWT)
     * @return SubscriptionResponseDTO ou null se não houver assinatura
     */
    @GetMapping("/me")
    @Operation(summary = "Buscar assinatura atual", description = "Retorna o status da assinatura atual do usuário autenticado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Assinatura retornada (pode ser null)"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<SubscriptionResponseDTO> getCurrentSubscription(
            @AuthenticationPrincipal AuthenticatedUser currentUser) {
        SubscriptionResponseDTO subscription = subscriptionService.getCurrentSubscription(userId(currentUser));
        // Se não houver subscription, retornar 200 com body vazio ao invés de 404
        if (subscription == null) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.ok(subscription);
    }

    /**
     * Cancela a assinatura ativa do usuário autenticado.
     *
     * @param userId ID do usuário autenticado (extraído do token JWT)
     * @return 204 No Content
     */
    @DeleteMapping("/cancel")
    @Operation(summary = "Cancelar assinatura", description = "Cancela a assinatura ativa do usuário autenticado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Assinatura cancelada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autenticado")
    })
    public ResponseEntity<Void> cancelSubscription(@AuthenticationPrincipal AuthenticatedUser currentUser) {
        subscriptionService.cancelActiveSubscriptions(userId(currentUser));
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/webhook/pagseguro")
    @Operation(summary = "Webhook PagSeguro", description = "Processa notificações de pagamento do PagSeguro")
    public ResponseEntity<Void> handlePagSeguroWebhook(@Valid @RequestBody SubscriptionWebhookRequestDTO request) {
        subscriptionService.processarWebhook(request.chargeId(), request.status());
        return ResponseEntity.ok().build();
    }

    private UUID userId(AuthenticatedUser currentUser) {
        if (currentUser == null || currentUser.userId() == null) {
            throw new AccessDeniedException("Usuário não autenticado");
        }
        return currentUser.userId();
    }
}
