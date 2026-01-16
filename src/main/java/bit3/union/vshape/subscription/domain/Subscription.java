package bit3.union.vshape.subscription.domain;

import bit3.union.vshape.user.domain.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidade que representa uma assinatura de usuário.
 * Cada usuário pode ter apenas uma assinatura PREMIUM ativa por vez.
 * 
 * <p>Esta é a ÚNICA fonte de verdade para controle de acesso premium.
 */
@Entity
@Table(name = "subscriptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User usuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SubscriptionType tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SubscriptionStatus status;

    @Column(nullable = false)
    private LocalDateTime iniciadaEm;

    private LocalDateTime terminaEm;

    @Column(nullable = false, updatable = false)
    private LocalDateTime criadaEm;

    @Column(name = "provider_reference", length = 80, unique = true)
    private String providerReference;

    @Column(name = "payment_provider", length = 40)
    private String paymentProvider = "PAGSEGURO";

    @Column(name = "checkout_url", length = 500)
    private String checkoutUrl;

    @Column(name = "status_atualizado_em")
    private LocalDateTime statusAtualizadoEm;

    @Column(name = "external_charge_id", length = 80)
    private String externalChargeId;

    @PrePersist
    protected void onCreate() {
        criadaEm = LocalDateTime.now();
    }

    /**
     * Construtor para criação de nova assinatura.
     */
    public Subscription(User usuario, SubscriptionType tipo, SubscriptionStatus status, LocalDateTime iniciadaEm, LocalDateTime terminaEm) {
        this.usuario = usuario;
        this.tipo = tipo;
        this.status = status;
        this.iniciadaEm = iniciadaEm;
        this.terminaEm = terminaEm;
        this.statusAtualizadoEm = LocalDateTime.now();
    }

    /**
     * Verifica se a assinatura está ativa e válida.
     * 
     * @return true se status é ACTIVE e está dentro do período de validade
     */
    public boolean estaAtivaEValida() {
        if (status != SubscriptionStatus.ACTIVE) {
            return false;
        }
        LocalDateTime now = LocalDateTime.now();
        return now.isAfter(iniciadaEm) && (terminaEm == null || now.isBefore(terminaEm));
    }

    /**
     * Cancela a assinatura alterando o status para CANCELED.
     */
    public void cancelar() {
        this.status = SubscriptionStatus.CANCELED;
        this.statusAtualizadoEm = LocalDateTime.now();
    }

    /**
     * Registra que a assinatura está aguardando confirmação do PagSeguro.
     */
    public void marcarComoPendente(String providerReference, String checkoutUrl, String externalChargeId) {
        this.providerReference = providerReference;
        this.checkoutUrl = checkoutUrl;
        this.externalChargeId = externalChargeId;
        this.status = SubscriptionStatus.PENDING_PAYMENT;
        this.statusAtualizadoEm = LocalDateTime.now();
    }

    /**
     * Atualiza o status conforme retorno do provedor de pagamento.
     */
    public void atualizarStatus(SubscriptionStatus novoStatus, LocalDateTime novaDataTermino) {
        this.status = novoStatus;
        this.terminaEm = novaDataTermino;
        this.statusAtualizadoEm = LocalDateTime.now();
    }
}
