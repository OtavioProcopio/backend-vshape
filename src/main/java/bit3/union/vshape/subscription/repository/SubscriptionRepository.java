package bit3.union.vshape.subscription.repository;

import bit3.union.vshape.subscription.domain.Subscription;
import bit3.union.vshape.subscription.domain.SubscriptionStatus;
import bit3.union.vshape.subscription.domain.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositório para operações com assinaturas.
 */
@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, UUID> {

    /**
     * Busca assinatura ativa PREMIUM do usuário.
     */
    @Query("SELECT s FROM Subscription s WHERE s.usuario.id = :usuarioId AND s.tipo = :type AND s.status = :status")
    Optional<Subscription> findByUsuarioIdAndTypeAndStatus(UUID usuarioId, SubscriptionType type, SubscriptionStatus status);

    /**
     * Busca todas as assinaturas ativas do usuário.
     */
    List<Subscription> findByUsuarioIdAndStatus(UUID usuarioId, SubscriptionStatus status);

    /**
     * Busca a assinatura mais recente do usuário.
     */
    @Query(value = "SELECT * FROM subscriptions s WHERE s.user_id = :usuarioId ORDER BY s.criada_em DESC LIMIT 1", nativeQuery = true)
    Optional<Subscription> findLatestByUsuarioId(UUID usuarioId);

    Optional<Subscription> findByExternalChargeId(String externalChargeId);

    /**
     * Verifica se usuário possui assinatura PREMIUM ativa.
     */
    @Query("SELECT COUNT(s) > 0 FROM Subscription s WHERE s.usuario.id = :usuarioId AND s.tipo = 'PREMIUM' AND s.status = 'ACTIVE' AND s.iniciadaEm <= CURRENT_TIMESTAMP AND (s.terminaEm IS NULL OR s.terminaEm > CURRENT_TIMESTAMP)")
    boolean hasActivePremiumSubscription(UUID usuarioId);
}
