package bit3.union.vshape.ai.service;

import bit3.union.vshape.shared.enums.SexoBiologico;
import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.domain.UserBodyRecord;
import bit3.union.vshape.user.domain.UserGoal;
import bit3.union.vshape.user.domain.UserProfile;
import bit3.union.vshape.user.repository.UserBodyRecordRepository;
import bit3.union.vshape.user.repository.UserGoalRepository;
import bit3.union.vshape.user.repository.UserProfileRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AiReportServiceTest {

    @Mock
    private GeminiClient geminiClient;

    @Mock
    private UserProfileRepository userProfileRepository;

    @Mock
    private UserGoalRepository userGoalRepository;

    @Mock
    private UserBodyRecordRepository userBodyRecordRepository;

    @InjectMocks
    private AiReportService aiReportService;

    private UUID userId;
    private User user;
    private UserProfile profile;
    private UserGoal goal;
    private UserBodyRecord bodyRecord;

    @BeforeEach
    void setUp() {
        userId = UUID.randomUUID();
        user = new User("test@vshape.com", "password");
        user.setId(userId);

        profile = new UserProfile(user, "João", LocalDate.of(1990, 1, 15), SexoBiologico.MASCULINO, 180);
        goal = new UserGoal(user, UserGoalType.HIPERTROFIA, "Ganhar massa muscular");
        goal.setAtivo(true);
        
        bodyRecord = new UserBodyRecord(user, new BigDecimal("85.5"));
        bodyRecord.setCinturaCm(new BigDecimal("90"));
        bodyRecord.setDataRegistro(LocalDateTime.now());
    }

    @Test
    void generateDailyReport_ShouldBuildPromptWithUserData() {
        // Given
        when(userProfileRepository.findByUsuarioId(userId)).thenReturn(Optional.of(profile));
        when(userGoalRepository.findByUsuarioIdAndAtivoTrue(userId)).thenReturn(Optional.of(goal));
        when(userBodyRecordRepository.findByUsuarioIdOrderByDataRegistroDesc(userId)).thenReturn(List.of(bodyRecord));
        when(geminiClient.generateContent(anyString())).thenReturn("Dica do dia!");

        // When
        String result = aiReportService.generateDailyReport(userId);

        // Then
        assertNotNull(result);
        assertEquals("Dica do dia!", result);

        // Verify prompt was built with user data
        ArgumentCaptor<String> promptCaptor = ArgumentCaptor.forClass(String.class);
        verify(geminiClient).generateContent(promptCaptor.capture());
        
        String prompt = promptCaptor.getValue();
        assertTrue(prompt.contains("João"));
        assertTrue(prompt.contains("HIPERTROFIA"));
        assertTrue(prompt.contains("85.5"));
        assertTrue(prompt.contains("DICA DIÁRIA"));
    }

    @Test
    void generateWeeklyReport_ShouldBuildPromptForWeeklyReport() {
        // Given
        when(userProfileRepository.findByUsuarioId(userId)).thenReturn(Optional.of(profile));
        when(userGoalRepository.findByUsuarioIdAndAtivoTrue(userId)).thenReturn(Optional.of(goal));
        when(userBodyRecordRepository.findByUsuarioIdOrderByDataRegistroDesc(userId)).thenReturn(List.of(bodyRecord));
        when(geminiClient.generateContent(anyString())).thenReturn("Relatório semanal!");

        // When
        String result = aiReportService.generateWeeklyReport(userId);

        // Then
        assertNotNull(result);
        assertEquals("Relatório semanal!", result);

        // Verify prompt was built for weekly report
        ArgumentCaptor<String> promptCaptor = ArgumentCaptor.forClass(String.class);
        verify(geminiClient).generateContent(promptCaptor.capture());
        
        String prompt = promptCaptor.getValue();
        assertTrue(prompt.contains("SEMANAL"));
    }

    @Test
    void generateDailyReport_ShouldHandleMissingProfile() {
        // Given
        when(userProfileRepository.findByUsuarioId(userId)).thenReturn(Optional.empty());
        when(userGoalRepository.findByUsuarioIdAndAtivoTrue(userId)).thenReturn(Optional.empty());
        when(userBodyRecordRepository.findByUsuarioIdOrderByDataRegistroDesc(userId)).thenReturn(List.of());
        when(geminiClient.generateContent(anyString())).thenReturn("Dica genérica!");

        // When
        String result = aiReportService.generateDailyReport(userId);

        // Then
        assertNotNull(result);
        assertEquals("Dica genérica!", result);
    }

    @Test
    void generateWeeklyReport_ShouldIncludeMultipleBodyRecords() {
        // Given
        UserBodyRecord record2 = new UserBodyRecord(user, new BigDecimal("84.0"));
        record2.setDataRegistro(LocalDateTime.now().minusDays(7));
        
        when(userProfileRepository.findByUsuarioId(userId)).thenReturn(Optional.of(profile));
        when(userGoalRepository.findByUsuarioIdAndAtivoTrue(userId)).thenReturn(Optional.of(goal));
        when(userBodyRecordRepository.findByUsuarioIdOrderByDataRegistroDesc(userId))
            .thenReturn(List.of(bodyRecord, record2));
        when(geminiClient.generateContent(anyString())).thenReturn("Relatório com histórico!");

        // When
        String result = aiReportService.generateWeeklyReport(userId);

        // Then
        assertNotNull(result);
        
        ArgumentCaptor<String> promptCaptor = ArgumentCaptor.forClass(String.class);
        verify(geminiClient).generateContent(promptCaptor.capture());
        
        String prompt = promptCaptor.getValue();
        assertTrue(prompt.contains("85.5"));
        assertTrue(prompt.contains("84.0"));
    }
}
