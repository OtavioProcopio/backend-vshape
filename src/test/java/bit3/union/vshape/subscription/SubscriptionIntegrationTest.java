package bit3.union.vshape.subscription;

import bit3.union.vshape.shared.exception.SubscriptionNotFoundException;
import bit3.union.vshape.subscription.domain.SubscriptionStatus;
import bit3.union.vshape.subscription.domain.SubscriptionType;
import bit3.union.vshape.subscription.dto.SubscriptionResponseDTO;
import bit3.union.vshape.subscription.service.SubscriptionService;
import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;


import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de integração para o fluxo completo de assinaturas.
 */
@SpringBootTest
@Transactional
class SubscriptionIntegrationTest {

    @Autowired
    private SubscriptionService subscriptionService;


    @Autowired
    private UserRepository userRepository;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User("integration-test@vshape.com", "password123");
        testUser = userRepository.save(testUser);
    }

    @Test
    void fullSubscriptionFlow_ShouldWork() {
        // 1. Inicialmente, usuário não tem assinatura premium
        assertFalse(subscriptionService.hasActivePremiumSubscription(testUser.getId()));
        assertThrows(SubscriptionNotFoundException.class, () -> subscriptionService.getCurrentSubscription(testUser.getId()));

        // 2. Criar assinatura premium
        SubscriptionResponseDTO subscription = subscriptionService.createPremiumSubscription(testUser.getId());
        
        assertNotNull(subscription);
        assertEquals(SubscriptionType.PREMIUM, subscription.tipo());
        assertEquals(SubscriptionStatus.PENDING_PAYMENT, subscription.status());
        assertFalse(subscription.ativa());

        // 3. Buscar assinatura atual
        SubscriptionResponseDTO current = subscriptionService.getCurrentSubscription(testUser.getId());
        assertNotNull(current);
        assertEquals(subscription.id(), current.id());

        // 4. Criar nova assinatura (deve cancelar a anterior se ativa)
        SubscriptionResponseDTO newSubscription = subscriptionService.createPremiumSubscription(testUser.getId());
        
        assertNotNull(newSubscription);
        assertNotEquals(subscription.id(), newSubscription.id());

        // 5. Cancelar todas as assinaturas
        subscriptionService.cancelActiveSubscriptions(testUser.getId());
    }

    @Test
    void createSubscription_ShouldSetCorrectDates() {
        SubscriptionResponseDTO subscription = subscriptionService.createPremiumSubscription(testUser.getId());

        assertNotNull(subscription.iniciadaEm());
        assertNotNull(subscription.terminaEm());
        assertNotNull(subscription.criadaEm());
        
        // terminaEm deve ser aproximadamente 30 dias após iniciadaEm
        assertTrue(subscription.terminaEm().isAfter(subscription.iniciadaEm()));
    }
}
