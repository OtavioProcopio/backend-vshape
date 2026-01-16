package bit3.union.vshape.subscription.controller;

import bit3.union.vshape.auth.security.AuthenticatedUser;
import bit3.union.vshape.auth.security.JwtAuthenticationFilter;
import bit3.union.vshape.auth.security.PremiumAccessAspect;
import bit3.union.vshape.auth.service.JwtService;
import bit3.union.vshape.config.SecurityConfig;
import bit3.union.vshape.shared.exception.SubscriptionNotFoundException;
import bit3.union.vshape.subscription.domain.SubscriptionStatus;
import bit3.union.vshape.subscription.domain.SubscriptionType;
import bit3.union.vshape.subscription.dto.SubscriptionResponseDTO;
import bit3.union.vshape.subscription.service.SubscriptionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SubscriptionController.class)
@Import({SecurityConfig.class, JwtAuthenticationFilter.class})
class SubscriptionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private SubscriptionService subscriptionService;

    @MockitoBean
    private PremiumAccessAspect premiumAccessAspect;

    private UsernamePasswordAuthenticationToken getAuthToken(UUID userId) {
        return new UsernamePasswordAuthenticationToken(
            new AuthenticatedUser(userId, "test@vshape.com"),
            null,
            Collections.emptyList()
        );
    }

    @Test
    void createPremiumSubscription_ShouldReturn403_WhenNotAuthenticated() throws Exception {
        mockMvc.perform(post("/api/subscriptions/premium"))
                .andExpect(status().isForbidden());
    }

    @Test
    void createPremiumSubscription_ShouldReturn201_WhenAuthenticated() throws Exception {
        UUID userId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        SubscriptionResponseDTO response = new SubscriptionResponseDTO(
            UUID.randomUUID(),
            SubscriptionType.PREMIUM,
            SubscriptionStatus.ACTIVE,
            LocalDateTime.now(),
            LocalDateTime.now().plusDays(30),
            LocalDateTime.now(),
            true,
            "https://checkout.example.com",
            "provider-ref-123",
            "STRIPE"
        );

        when(subscriptionService.createPremiumSubscription(any(UUID.class))).thenReturn(response);

        mockMvc.perform(post("/api/subscriptions/premium")
            .with(authentication(getAuthToken(userId))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.tipo").value("PREMIUM"))
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.ativa").value(true));
    }

    @Test
    void getCurrentSubscription_ShouldReturn200_WithSubscription() throws Exception {
        UUID userId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        SubscriptionResponseDTO response = new SubscriptionResponseDTO(
            UUID.randomUUID(),
            SubscriptionType.PREMIUM,
            SubscriptionStatus.ACTIVE,
            LocalDateTime.now(),
            LocalDateTime.now().plusDays(30),
            LocalDateTime.now(),
            true,
            "https://checkout.example.com",
            "provider-ref-123",
            "STRIPE"
        );

        when(subscriptionService.getCurrentSubscription(any(UUID.class))).thenReturn(response);

        mockMvc.perform(get("/api/subscriptions/me")
            .with(authentication(getAuthToken(userId))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tipo").value("PREMIUM"));
    }

    @Test
    void getCurrentSubscription_ShouldReturn404_WhenNotFound() throws Exception {
        UUID userId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        when(subscriptionService.getCurrentSubscription(any(UUID.class)))
            .thenThrow(new SubscriptionNotFoundException("Nenhuma assinatura encontrada"));

        mockMvc.perform(get("/api/subscriptions/me")
            .with(authentication(getAuthToken(userId))))
                .andExpect(status().isNotFound());
    }

    @Test
    void cancelSubscription_ShouldReturn204() throws Exception {
        UUID userId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");

        mockMvc.perform(delete("/api/subscriptions/cancel")
            .with(authentication(getAuthToken(userId))))
                .andExpect(status().isNoContent());
    }

    @Test
    void getSubscription_ShouldReturn403_WhenNotAuthenticated() throws Exception {
        mockMvc.perform(get("/api/subscriptions/me"))
                .andExpect(status().isForbidden());
    }
}
