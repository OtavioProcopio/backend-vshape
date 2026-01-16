package bit3.union.vshape.ai.controller;

import bit3.union.vshape.ai.service.AiReportService;
import bit3.union.vshape.auth.security.AuthenticatedUser;
import bit3.union.vshape.auth.security.JwtAuthenticationFilter;
import bit3.union.vshape.auth.security.PremiumAccessAspect;
import bit3.union.vshape.auth.service.JwtService;
import bit3.union.vshape.config.SecurityConfig;
import bit3.union.vshape.subscription.service.SubscriptionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AiController.class)
@Import({SecurityConfig.class, JwtAuthenticationFilter.class, PremiumAccessAspect.class})
@org.springframework.context.annotation.EnableAspectJAutoProxy
class AiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private AiReportService aiReportService;

    @MockitoBean
    private SubscriptionService subscriptionService;

    private UsernamePasswordAuthenticationToken getAuthToken(UUID userId) {
        return new UsernamePasswordAuthenticationToken(
            new AuthenticatedUser(userId, "test@vshape.com"),
            null,
            Collections.emptyList()
        );
    }

    @Test
    void getDailyTip_ShouldReturnTip_WhenUserHasActiveSubscription() throws Exception {
        UUID userId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        when(subscriptionService.hasActivePremiumSubscription(userId)).thenReturn(true);
        when(aiReportService.generateDailyReport(any(UUID.class))).thenReturn("Dica do dia!");

        mockMvc.perform(get("/api/ai/daily-tip")
            .with(authentication(getAuthToken(userId))))
                .andExpect(status().isOk())
                .andExpect(content().string("Dica do dia!"));
    }

    @Test
    void getDailyTip_ShouldReturn403_WhenNoSubscription() throws Exception {
        UUID userId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        when(subscriptionService.hasActivePremiumSubscription(userId)).thenReturn(false);

        mockMvc.perform(get("/api/ai/daily-tip")
            .with(authentication(getAuthToken(userId))))
                .andExpect(status().isForbidden());
    }

    @Test
    void getDailyTip_ShouldReturn403_WhenNotAuthenticated() throws Exception {
        mockMvc.perform(get("/api/ai/daily-tip"))
                .andExpect(status().isForbidden());
    }

    @Test
    void getDailyReport_ShouldReturnReport_WhenPremium() throws Exception {
        UUID userId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        when(subscriptionService.hasActivePremiumSubscription(userId)).thenReturn(true);
        when(aiReportService.generateDailyReport(any(UUID.class))).thenReturn("Relatório diário!");

        mockMvc.perform(get("/api/ai/report/daily")
            .with(authentication(getAuthToken(userId))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.report").value("Relatório diário!"))
                .andExpect(jsonPath("$.type").value("DAILY"));
    }

    @Test
    void getWeeklyReport_ShouldReturnReport_WhenPremium() throws Exception {
        UUID userId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        when(subscriptionService.hasActivePremiumSubscription(userId)).thenReturn(true);
        when(aiReportService.generateWeeklyReport(any(UUID.class))).thenReturn("Relatório semanal!");

        mockMvc.perform(get("/api/ai/report/weekly")
            .with(authentication(getAuthToken(userId))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.report").value("Relatório semanal!"))
                .andExpect(jsonPath("$.type").value("WEEKLY"));
    }

    @Test
    void getWeeklyReport_ShouldReturn403_WhenNoSubscription() throws Exception {
        UUID userId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        when(subscriptionService.hasActivePremiumSubscription(userId)).thenReturn(false);

        mockMvc.perform(get("/api/ai/report/weekly")
            .with(authentication(getAuthToken(userId))))
                .andExpect(status().isForbidden());
    }
}