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
import bit3.union.vshape.subscription.repository.SubscriptionRepository;
import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SubscriptionServiceTest {

    @Mock
    private SubscriptionRepository subscriptionRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PagSeguroClient pagSeguroClient;

    @InjectMocks
    private SubscriptionService subscriptionService;

    private UUID userId;
    private User user;

    @BeforeEach
    void setUp() {
        userId = UUID.randomUUID();
        user = new User("test@vshape.com", "password");
        user.setId(userId);
    }

    @Test
    void createPremiumSubscription_ShouldCreateNewSubscription() {
        // Given
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(subscriptionRepository.findByUsuarioIdAndStatus(userId, SubscriptionStatus.ACTIVE))
            .thenReturn(List.of());
        when(pagSeguroClient.createCheckout(any(User.class)))
            .thenReturn(new SubscriptionCheckoutResponse("url", "ref", "charge"));

        when(subscriptionRepository.save(any(Subscription.class))).thenAnswer(invocation -> {
            Subscription s = invocation.getArgument(0);
            s.setId(UUID.randomUUID());
            s.setCriadaEm(LocalDateTime.now());
            return s;
        });

        // When
        SubscriptionResponseDTO result = subscriptionService.createPremiumSubscription(userId);

        // Then
        assertNotNull(result);
        assertEquals(SubscriptionType.PREMIUM, result.tipo());
        assertEquals(SubscriptionStatus.PENDING_PAYMENT, result.status());
        assertFalse(result.ativa());
        
        verify(subscriptionRepository).save(any(Subscription.class));
    }

    @Test
    void createPremiumSubscription_ShouldCancelExistingActive() {
        // Given
        Subscription existingSubscription = new Subscription(
            user, SubscriptionType.PREMIUM, SubscriptionStatus.ACTIVE,
            LocalDateTime.now().minusDays(10), LocalDateTime.now().plusDays(20)
        );
        existingSubscription.setId(UUID.randomUUID());

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(subscriptionRepository.findByUsuarioIdAndStatus(userId, SubscriptionStatus.ACTIVE))
            .thenReturn(List.of(existingSubscription));
        when(pagSeguroClient.createCheckout(any(User.class)))
            .thenReturn(new SubscriptionCheckoutResponse("url", "ref", "charge"));

        when(subscriptionRepository.save(any(Subscription.class))).thenAnswer(invocation -> {
            Subscription s = invocation.getArgument(0);
            if (s.getId() == null) {
                s.setId(UUID.randomUUID());
                s.setCriadaEm(LocalDateTime.now());
            }
            return s;
        });

        // When
        SubscriptionResponseDTO result = subscriptionService.createPremiumSubscription(userId);

        // Then
        assertNotNull(result);
        assertEquals(SubscriptionType.PREMIUM, result.tipo());
        
        // Verify old subscription was canceled
        assertEquals(SubscriptionStatus.CANCELED, existingSubscription.getStatus());
        
        // Verify save was called twice (cancel old + create new)
        verify(subscriptionRepository, times(2)).save(any(Subscription.class));
    }

    @Test
    void createPremiumSubscription_ShouldThrowWhenUserNotFound() {
        // Given
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(UserNotFoundException.class, 
            () -> subscriptionService.createPremiumSubscription(userId));
    }

    @Test
    void hasActivePremiumSubscription_ShouldReturnTrue_WhenActiveExists() {
        // Given
        when(subscriptionRepository.hasActivePremiumSubscription(userId)).thenReturn(true);

        // When
        boolean result = subscriptionService.hasActivePremiumSubscription(userId);

        // Then
        assertTrue(result);
    }

    @Test
    void hasActivePremiumSubscription_ShouldReturnFalse_WhenNoActiveExists() {
        // Given
        when(subscriptionRepository.hasActivePremiumSubscription(userId)).thenReturn(false);

        // When
        boolean result = subscriptionService.hasActivePremiumSubscription(userId);

        // Then
        assertFalse(result);
    }

    @Test
    void getCurrentSubscription_ShouldReturnDTO_WhenExists() {
        // Given
        Subscription subscription = new Subscription(
            user, SubscriptionType.PREMIUM, SubscriptionStatus.ACTIVE,
            LocalDateTime.now().minusDays(1), LocalDateTime.now().plusDays(29)
        );
        subscription.setId(UUID.randomUUID());
        subscription.setCriadaEm(LocalDateTime.now().minusDays(1));

        when(subscriptionRepository.findLatestByUsuarioId(userId)).thenReturn(Optional.of(subscription));

        // When
        SubscriptionResponseDTO result = subscriptionService.getCurrentSubscription(userId);

        // Then
        assertNotNull(result);
        assertEquals(SubscriptionType.PREMIUM, result.tipo());
        assertEquals(SubscriptionStatus.ACTIVE, result.status());
    }

    @Test
    void getCurrentSubscription_ShouldThrow_WhenNotExists() {
        // Given
        when(subscriptionRepository.findLatestByUsuarioId(userId)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(SubscriptionNotFoundException.class,
            () -> subscriptionService.getCurrentSubscription(userId));
    }

    @Test
    void cancelActiveSubscriptions_ShouldCancelAll() {
        // Given
        Subscription sub1 = new Subscription(user, SubscriptionType.PREMIUM, SubscriptionStatus.ACTIVE,
            LocalDateTime.now().minusDays(5), LocalDateTime.now().plusDays(25));
        sub1.setId(UUID.randomUUID());

        when(subscriptionRepository.findByUsuarioIdAndStatus(userId, SubscriptionStatus.ACTIVE))
            .thenReturn(List.of(sub1));
        when(subscriptionRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        // When
        subscriptionService.cancelActiveSubscriptions(userId);

        // Then
        assertEquals(SubscriptionStatus.CANCELED, sub1.getStatus());
        verify(subscriptionRepository).save(sub1);
    }

    @Test
    void processarWebhook_ShouldUpdateStatus() {
        Subscription subscription = new Subscription(
            user, SubscriptionType.PREMIUM, SubscriptionStatus.PENDING_PAYMENT,
            LocalDateTime.now(), LocalDateTime.now().plusDays(30)
        );
        subscription.setExternalChargeId("charge-1");

        when(subscriptionRepository.findByExternalChargeId("charge-1"))
            .thenReturn(Optional.of(subscription));
        when(pagSeguroClient.consultarPagamento("charge-1"))
            .thenReturn(new PagSeguroChargeStatusResponse("PAID", java.time.Duration.ofDays(30)));

        subscriptionService.processarWebhook("charge-1", "PAID");

        assertEquals(SubscriptionStatus.ACTIVE, subscription.getStatus());
        verify(subscriptionRepository).save(subscription);
    }
}
