package bit3.union.vshape.user.controller;

import bit3.union.vshape.shared.enums.SexoBiologico;
import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.user.dto.*;
import bit3.union.vshape.user.service.UserService;
import bit3.union.vshape.auth.service.JwtService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes de integração para UserController.
 * Valida endpoints REST, status HTTP e respostas JSON.
 */
@WebMvcTest(UserController.class)
@WithMockUser
@DisplayName("UserController Tests")
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private JwtService jwtService;

    private UUID userId;
    private UserResponseDTO userResponseDTO;

    @BeforeEach
    void setUp() {
        userId = UUID.randomUUID();
        userResponseDTO = new UserResponseDTO(
            userId,
            "test@example.com",
            true,
            LocalDateTime.now(),
            new UserResponseDTO.UserProfileDTO(
                "Test User",
                LocalDate.of(1990, 1, 1),
                SexoBiologico.MASCULINO,
                180
            )
        );
    }

    @Test
    @DisplayName("POST /api/users - Deve criar usuário com sucesso")
    void shouldCreateUserSuccessfully() throws Exception {
        // Given
        CreateUserDTO dto = new CreateUserDTO(
            "new@example.com",
            "password123",
            "New User",
            LocalDate.of(1995, 5, 15),
            SexoBiologico.FEMININO,
            165
        );

        when(userService.createUser(any(CreateUserDTO.class))).thenReturn(userResponseDTO);

        // When & Then
        mockMvc.perform(post("/api/users")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(userId.toString()))
            .andExpect(jsonPath("$.email").value(userResponseDTO.email()));

        verify(userService).createUser(any(CreateUserDTO.class));
    }

    @Test
    @DisplayName("GET /api/users/{id} - Deve retornar usuário por ID")
    void shouldGetUserById() throws Exception {
        // Given
        when(userService.getUserById(userId)).thenReturn(userResponseDTO);

        // When & Then
        mockMvc.perform(get("/api/users/{id}", userId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(userId.toString()))
            .andExpect(jsonPath("$.email").value("test@example.com"))
            .andExpect(jsonPath("$.perfil.nome").value("Test User"));

        verify(userService).getUserById(userId);
    }

    @Test
    @DisplayName("GET /api/users/{id}/dashboard - Deve retornar dashboard do usuário")
    void shouldGetUserDashboard() throws Exception {
        // Given
        UserDashboardDTO dashboardDTO = new UserDashboardDTO(
            userId,
            "test@example.com",
            new UserResponseDTO.UserProfileDTO(
                "Test User",
                LocalDate.of(1990, 1, 1),
                SexoBiologico.MASCULINO,
                180
            ),
            new UserPreferencesResponseDTO(true, null),
            new UserGoalResponseDTO(
                UUID.randomUUID(),
                UserGoalType.HIPERTROFIA,
                "Ganhar massa muscular",
                true,
                LocalDateTime.now()
            ),
            null
        );

        when(userService.getUserDashboard(userId)).thenReturn(dashboardDTO);

        // When & Then
        mockMvc.perform(get("/api/users/{id}/dashboard", userId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.userId").value(userId.toString()))
            .andExpect(jsonPath("$.perfil.nome").value("Test User"))
            .andExpect(jsonPath("$.activeGoal.tipo").value("HIPERTROFIA"));

        verify(userService).getUserDashboard(userId);
    }

    @Test
    @DisplayName("PUT /api/users/{id}/profile - Deve atualizar perfil do usuário")
    void shouldUpdateUserProfile() throws Exception {
        // Given
        UpdateUserProfileDTO dto = new UpdateUserProfileDTO(
            "Updated Name",
            LocalDate.of(1992, 3, 15),
            SexoBiologico.FEMININO,
            175
        );

        when(userService.updateUserProfile(eq(userId), any(UpdateUserProfileDTO.class)))
            .thenReturn(userResponseDTO);

        // When & Then
        mockMvc.perform(put("/api/users/{id}/profile", userId)
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(userId.toString()));

        verify(userService).updateUserProfile(eq(userId), any(UpdateUserProfileDTO.class));
    }

    @Test
    @DisplayName("PUT /api/users/{id}/preferences - Deve atualizar preferências do usuário")
    void shouldUpdateUserPreferences() throws Exception {
        // Given
        UpdateUserPreferencesDTO dto = new UpdateUserPreferencesDTO(true, null);

        // When & Then
        mockMvc.perform(put("/api/users/{id}/preferences", userId)
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
            .andExpect(status().isOk());

        verify(userService).updateUserPreferences(eq(userId), any(UpdateUserPreferencesDTO.class));
    }

    @Test
    @DisplayName("POST /api/users/{id}/goals - Deve adicionar objetivo ao usuário")
    void shouldAddGoal() throws Exception {
        // Given
        CreateUserGoalDTO dto = new CreateUserGoalDTO(
            UserGoalType.HIPERTROFIA,
            "Ganhar massa muscular"
        );

        UUID goalId = UUID.randomUUID();
        UserGoalResponseDTO goalResponse = new UserGoalResponseDTO(
            goalId,
            UserGoalType.HIPERTROFIA,
            "Ganhar massa muscular",
            false,
            LocalDateTime.now()
        );

        when(userService.addGoal(eq(userId), any(CreateUserGoalDTO.class))).thenReturn(goalResponse);

        // When & Then
        mockMvc.perform(post("/api/users/{id}/goals", userId)
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(goalId.toString()))
            .andExpect(jsonPath("$.tipo").value("HIPERTROFIA"));

        verify(userService).addGoal(eq(userId), any(CreateUserGoalDTO.class));
    }

    @Test
    @DisplayName("PUT /api/users/goals/{goalId}/activate - Deve ativar objetivo")
    void shouldActivateGoal() throws Exception {
        // Given
        UUID goalId = UUID.randomUUID();
        UserGoalResponseDTO goalResponse = new UserGoalResponseDTO(
            goalId,
            UserGoalType.EMAGRECIMENTO,
            "Perder gordura",
            true,
            LocalDateTime.now()
        );

        when(userService.activateGoal(goalId)).thenReturn(goalResponse);

        // When & Then
        mockMvc.perform(put("/api/users/goals/{goalId}/activate", goalId)
                .with(csrf()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(goalId.toString()))
            .andExpect(jsonPath("$.ativo").value(true));

        verify(userService).activateGoal(goalId);
    }

    @Test
    @DisplayName("GET /api/users/{id}/goals - Deve listar objetivos do usuário")
    void shouldGetUserGoals() throws Exception {
        // Given
        List<UserGoalResponseDTO> goals = List.of(
            new UserGoalResponseDTO(
                UUID.randomUUID(),
                UserGoalType.HIPERTROFIA,
                "Ganhar massa",
                true,
                LocalDateTime.now()
            ),
            new UserGoalResponseDTO(
                UUID.randomUUID(),
                UserGoalType.EMAGRECIMENTO,
                "Perder gordura",
                false,
                LocalDateTime.now()
            )
        );

        when(userService.getUserGoals(userId)).thenReturn(goals);

        // When & Then
        mockMvc.perform(get("/api/users/{id}/goals", userId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].tipo").value("HIPERTROFIA"))
            .andExpect(jsonPath("$[1].tipo").value("EMAGRECIMENTO"));

        verify(userService).getUserGoals(userId);
    }

    @Test
    @DisplayName("GET /api/users/{id}/goals/active - Deve retornar objetivo ativo")
    void shouldGetActiveGoal() throws Exception {
        // Given
        UserGoalResponseDTO activeGoal = new UserGoalResponseDTO(
            UUID.randomUUID(),
            UserGoalType.PERFORMANCE,
            "Melhorar performance",
            true,
            LocalDateTime.now()
        );

        when(userService.getActiveGoal(userId)).thenReturn(activeGoal);

        // When & Then
        mockMvc.perform(get("/api/users/{id}/goals/active", userId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.tipo").value("PERFORMANCE"))
            .andExpect(jsonPath("$.ativo").value(true));

        verify(userService).getActiveGoal(userId);
    }

    @Test
    @DisplayName("POST /api/users/{id}/body-records - Deve adicionar registro corporal")
    void shouldAddBodyRecord() throws Exception {
        // Given
        CreateBodyRecordDTO dto = new CreateBodyRecordDTO(
            new BigDecimal("80.5"),
            new BigDecimal("85.0"),
            new BigDecimal("100.0"),
            new BigDecimal("105.0"),
            new BigDecimal("35.0"),
            new BigDecimal("55.0")
        );

        UUID recordId = UUID.randomUUID();
        BodyRecordResponseDTO recordResponse = new BodyRecordResponseDTO(
            recordId,
            new BigDecimal("80.5"),
            new BigDecimal("85.0"),
            new BigDecimal("100.0"),
            new BigDecimal("105.0"),
            new BigDecimal("35.0"),
            new BigDecimal("55.0"),
            LocalDateTime.now()
        );

        when(userService.addBodyRecord(eq(userId), any(CreateBodyRecordDTO.class)))
            .thenReturn(recordResponse);

        // When & Then
        mockMvc.perform(post("/api/users/{id}/body-records", userId)
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(recordId.toString()))
            .andExpect(jsonPath("$.pesoKg").value(80.5));

        verify(userService).addBodyRecord(eq(userId), any(CreateBodyRecordDTO.class));
    }

    @Test
    @DisplayName("GET /api/users/{id}/body-records/latest - Deve retornar último registro corporal")
    void shouldGetLatestBodyRecord() throws Exception {
        // Given
        BodyRecordResponseDTO latestRecord = new BodyRecordResponseDTO(
            UUID.randomUUID(),
            new BigDecimal("82.0"),
            new BigDecimal("86.0"),
            new BigDecimal("101.0"),
            new BigDecimal("106.0"),
            new BigDecimal("36.0"),
            new BigDecimal("56.0"),
            LocalDateTime.now()
        );

        when(userService.getLatestBodyRecord(userId)).thenReturn(latestRecord);

        // When & Then
        mockMvc.perform(get("/api/users/{id}/body-records/latest", userId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.pesoKg").value(82.0));

        verify(userService).getLatestBodyRecord(userId);
    }

    @Test
    @DisplayName("GET /api/users/{id}/body-records/history - Deve retornar histórico de registros corporais")
    void shouldGetBodyRecordHistory() throws Exception {
        // Given
        List<BodyRecordResponseDTO> history = List.of(
            new BodyRecordResponseDTO(
                UUID.randomUUID(),
                new BigDecimal("82.0"),
                null, null, null, null, null,
                LocalDateTime.now()
            ),
            new BodyRecordResponseDTO(
                UUID.randomUUID(),
                new BigDecimal("80.0"),
                null, null, null, null, null,
                LocalDateTime.now().minusDays(7)
            )
        );

        when(userService.getBodyRecordHistory(userId)).thenReturn(history);

        // When & Then
        mockMvc.perform(get("/api/users/{id}/body-records/history", userId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].pesoKg").value(82.0))
            .andExpect(jsonPath("$[1].pesoKg").value(80.0));

        verify(userService).getBodyRecordHistory(userId);
    }
}
