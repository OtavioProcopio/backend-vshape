package bit3.union.vshape.subscription.service;

import bit3.union.vshape.shared.exception.SubscriptionNotFoundException;
import bit3.union.vshape.shared.exception.UserNotFoundException;
import bit3.union.vshape.subscription.domain.Subscription;
import bit3.union.vshape.subscription.domain.SubscriptionStatus;
import bit3.union.vshape.subscription.domain.SubscriptionType;
import bit3.union.vshape.subscription.dto.SubscriptionCheckoutResponse;
import bit3.union.vshape.subscription.dto.SubscriptionResponseDTO;
import bit3.union.vshape.subscription.integration.pagseguro.PagSeguroChargeStatusResponse;
import bit3.union.vshape.subscription.integration.pagseguro.PagSeguroClient;
import bit3.union.vshape.subscription.mapper.SubscriptionMapper;
import bit3.union.vshape.subscription.repository.SubscriptionRepository;
import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

/**
 * Serviço responsável por gerenciar assinaturas de usuários.
 */
@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;
    private final PagSeguroClient pagSeguroClient;

    public SubscriptionService(SubscriptionRepository subscriptionRepository,
                               UserRepository userRepository,
                               PagSeguroClient pagSeguroClient) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
        this.pagSeguroClient = pagSeguroClient;
    }

    /**
     * Cria uma assinatura PREMIUM para o usuário.
     * Cancela qualquer assinatura ativa existente.
     *
     * @param userId ID do usuário
     * @return DTO da nova assinatura criada
     */
    @Transactional
    public SubscriptionResponseDTO createPremiumSubscription(UUID userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(userId));

        // Cancela assinaturas ativas existentes
        cancelActiveSubscriptions(userId);

        Subscription subscription = new Subscription(
            user,
            SubscriptionType.PREMIUM,
            SubscriptionStatus.PENDING_PAYMENT,
            LocalDateTime.now(),
            LocalDateTime.now().plusDays(30)
        );

        // Faz chamada ao PagSeguro para gerar checkout
        SubscriptionCheckoutResponse checkout = pagSeguroClient.createCheckout(user);
        subscription.marcarComoPendente(checkout.reference(), checkout.checkoutUrl(), checkout.chargeId());

        Subscription saved = subscriptionRepository.save(subscription);
        return SubscriptionMapper.toResponseDTO(saved);
    }

    /**
     * Cancela todas as assinaturas ativas do usuário.
     *
     * @param userId ID do usuário
     */
    @Transactional
    public void cancelActiveSubscriptions(UUID userId) {
        subscriptionRepository.findByUsuarioIdAndStatus(userId, SubscriptionStatus.ACTIVE)
            .forEach(subscription -> {
                subscription.cancelar();
                subscriptionRepository.save(subscription);
            });
    }

    /**
     * Retorna a assinatura atual (mais recente) do usuário.
     *
     * @param userId ID do usuário
     * @return DTO da assinatura
     * @throws SubscriptionNotFoundException se não houver assinatura
     */
    public SubscriptionResponseDTO getCurrentSubscription(UUID userId) {
        return subscriptionRepository.findLatestByUsuarioId(userId)
            .map(SubscriptionMapper::toResponseDTO)
            .orElseThrow(() -> new SubscriptionNotFoundException("Nenhuma assinatura encontrada para o usuário"));
    }

    /**
     * Verifica se o usuário possui assinatura PREMIUM ativa.
     *
     * @param userId ID do usuário
     * @return true se tiver assinatura PREMIUM ativa
     */
    public boolean hasActivePremiumSubscription(UUID userId) {
        return subscriptionRepository.hasActivePremiumSubscription(userId);
    }

    /**
     * Busca a assinatura PREMIUM ativa do usuário.
     *
     * @param userId ID do usuário
     * @return Optional com a assinatura se existir
     */
    public Optional<Subscription> getActivePremiumSubscription(UUID userId) {
        return subscriptionRepository.findByUsuarioIdAndTypeAndStatus(
            userId, 
            SubscriptionType.PREMIUM, 
            SubscriptionStatus.ACTIVE
        ).filter(Subscription::estaAtivaEValida);
    }

    /**
     * Processa notificações enviadas pelo PagSeguro via webhook.
     */
    @Transactional
    public void processarWebhook(String chargeId, String novoStatus) {
        Subscription subscription = subscriptionRepository
            .findByExternalChargeId(chargeId)
            .orElseThrow(() -> new SubscriptionNotFoundException("Assinatura não encontrada para charge " + chargeId));

        PagSeguroChargeStatusResponse chargeStatus = pagSeguroClient.consultarPagamento(chargeId);

        SubscriptionStatus mappedStatus = mapStatus(novoStatus != null ? novoStatus : chargeStatus.status());
        LocalDateTime novaDataTermino = mappedStatus == SubscriptionStatus.ACTIVE
            ? LocalDateTime.now().plus(chargeStatus.validity())
            : subscription.getTerminaEm();

        subscription.atualizarStatus(mappedStatus, novaDataTermino);
        subscriptionRepository.save(subscription);
    }

    private SubscriptionStatus mapStatus(String providerStatus) {
        return switch (providerStatus.toUpperCase()) {
            case "PAID", "ACTIVE" -> SubscriptionStatus.ACTIVE;
            case "PENDING", "IN_ANALYSIS" -> SubscriptionStatus.PENDING_PAYMENT;
            case "CANCELED", "REFUNDED" -> SubscriptionStatus.CANCELED;
            default -> SubscriptionStatus.FAILED;
        };
    }
}
