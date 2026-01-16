package bit3.union.vshape.diet.controller;

import bit3.union.vshape.auth.security.AuthenticatedUser;
import bit3.union.vshape.auth.security.JwtAuthenticationFilter;
import bit3.union.vshape.auth.security.PremiumAccessAspect;
import bit3.union.vshape.auth.service.JwtService;
import bit3.union.vshape.config.SecurityConfig;
import bit3.union.vshape.diet.dto.*;
import bit3.union.vshape.diet.exception.DietaNotFoundException;
import bit3.union.vshape.diet.service.DietaService;
import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.subscription.service.SubscriptionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DietaController.class)
@Import({SecurityConfig.class, JwtAuthenticationFilter.class})
@DisplayName("DietaController - Testes de Integração")
class DietaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DietaService dietaService;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private SubscriptionService subscriptionService;

    @MockitoBean
    private PremiumAccessAspect premiumAccessAspect;

    private static final UUID USER_ID = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
    private static final UUID DIETA_ID = UUID.fromString("223e4567-e89b-12d3-a456-426614174000");

    private UsernamePasswordAuthenticationToken getAuthToken(UUID userId) {
        return new UsernamePasswordAuthenticationToken(
            new AuthenticatedUser(userId, "test@vshape.com"),
            null,
            Collections.emptyList()
        );
    }

    @Test
    @WithMockUser
    @DisplayName("Deve listar dietas padrão")
    void deveListarDietasPadroes() throws Exception {
        // Arrange
        DietaSummaryDTO dieta = new DietaSummaryDTO(
            UUID.randomUUID(),
            "Dieta Hipertrofia 3000 kcal",
            "Dieta rica em proteínas",
            UserGoalType.HIPERTROFIA,
            3000,
            true,
            6
        );

        when(dietaService.listarDietasPadroes()).thenReturn(List.of(dieta));

        // Act & Assert
        mockMvc.perform(get("/api/diet/dietas/padroes")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].nome").value("Dieta Hipertrofia 3000 kcal"))
            .andExpect(jsonPath("$[0].padrao").value(true))
            .andExpect(jsonPath("$[0].caloriasTotais").value(3000));
    }

    @Test
    @WithMockUser
    @DisplayName("Deve listar dietas padrão por objetivo")
    void deveListarDietasPadroesPorObjetivo() throws Exception {
        // Arrange
        DietaSummaryDTO dieta = new DietaSummaryDTO(
            UUID.randomUUID(),
            "Dieta Emagrecimento Low Carb",
            "Dieta com baixo carboidrato",
            UserGoalType.EMAGRECIMENTO,
            1800,
            true,
            5
        );

        when(dietaService.listarDietasPadroesPorObjetivo(UserGoalType.EMAGRECIMENTO))
            .thenReturn(List.of(dieta));

        // Act & Assert
        mockMvc.perform(get("/api/diet/dietas/padroes/objetivo/EMAGRECIMENTO")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].objetivo").value("EMAGRECIMENTO"))
            .andExpect(jsonPath("$[0].caloriasTotais").value(1800));
    }

    @Test
    @DisplayName("Deve retornar 403 quando não autenticado")
    void deveRetornar403QuandoNaoAutenticado() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/diet/dietas/padroes")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Deve listar todas as dietas disponíveis")
    void deveListarTodasDisponiveis() throws Exception {
        // Arrange
        DietaSummaryDTO dieta1 = new DietaSummaryDTO(
            UUID.randomUUID(), "Dieta Padrão", "Descrição", 
            UserGoalType.HIPERTROFIA, 2500, true, 5
        );
        DietaSummaryDTO dieta2 = new DietaSummaryDTO(
            UUID.randomUUID(), "Minha Dieta", "Descrição", 
            UserGoalType.HIPERTROFIA, 2800, false, 6
        );

        when(dietaService.listarTodasDisponiveis(USER_ID))
            .thenReturn(List.of(dieta1, dieta2));

        // Act & Assert
        mockMvc.perform(get("/api/diet/dietas")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("Deve listar minhas dietas personalizadas")
    void deveListarMinhasDietas() throws Exception {
        // Arrange
        DietaSummaryDTO dieta = new DietaSummaryDTO(
            UUID.randomUUID(), "Minha Dieta Custom", "Descrição", 
            UserGoalType.HIPERTROFIA, 2200, false, 5
        );

        when(dietaService.listarDietasDoUsuario(USER_ID))
            .thenReturn(List.of(dieta));

        // Act & Assert
        mockMvc.perform(get("/api/diet/dietas/minhas")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].padrao").value(false));
    }

    @Test
    @DisplayName("Deve listar dietas ativas")
    void deveListarDietasAtivas() throws Exception {
        // Arrange
        DietaSummaryDTO dieta = new DietaSummaryDTO(
            UUID.randomUUID(), "Dieta Ativa", "Descrição", 
            UserGoalType.EMAGRECIMENTO, 1800, true, 4
        );

        when(dietaService.listarDietasAtivasDoUsuario(USER_ID))
            .thenReturn(List.of(dieta));

        // Act & Assert
        mockMvc.perform(get("/api/diet/dietas/ativas")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].nome").value("Dieta Ativa"));
    }

    @Test
    @WithMockUser
    @DisplayName("Deve buscar dieta por ID")
    void deveBuscarDietaPorId() throws Exception {
        // Arrange
        DietaResponseDTO dieta = new DietaResponseDTO(
            DIETA_ID, "Dieta Completa", "Descrição detalhada",
            UserGoalType.HIPERTROFIA, 3000, 200.0, 350.0, 80.0,
            true, null, new ArrayList<>(), LocalDateTime.now(), LocalDateTime.now()
        );

        when(dietaService.buscarPorId(DIETA_ID)).thenReturn(dieta);

        // Act & Assert
        mockMvc.perform(get("/api/diet/dietas/" + DIETA_ID)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(DIETA_ID.toString()))
            .andExpect(jsonPath("$.nome").value("Dieta Completa"))
            .andExpect(jsonPath("$.caloriasTotais").value(3000));
    }

    @Test
    @WithMockUser
    @DisplayName("Deve retornar 404 ao buscar dieta inexistente")
    void deveRetornar404AoBuscarDietaInexistente() throws Exception {
        // Arrange
        when(dietaService.buscarPorId(any(UUID.class)))
            .thenThrow(new DietaNotFoundException("Dieta não encontrada"));

        // Act & Assert
        mockMvc.perform(get("/api/diet/dietas/" + DIETA_ID)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve criar dieta personalizada")
    void deveCriarDietaPersonalizada() throws Exception {
        // Arrange
        CreateDietaDTO createDTO = new CreateDietaDTO(
            "Nova Dieta", "Descrição da nova dieta",
            UserGoalType.HIPERTROFIA, 2800, 180.0, 320.0, 75.0,
            new ArrayList<>()
        );

        DietaResponseDTO responseDTO = new DietaResponseDTO(
            UUID.randomUUID(), "Nova Dieta", "Descrição da nova dieta",
            UserGoalType.HIPERTROFIA, 2800, 180.0, 320.0, 75.0,
            false, USER_ID, new ArrayList<>(), LocalDateTime.now(), LocalDateTime.now()
        );

        when(dietaService.criar(any(UUID.class), any(CreateDietaDTO.class)))
            .thenReturn(responseDTO);

        // Act & Assert
        mockMvc.perform(post("/api/diet/dietas")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createDTO)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.nome").value("Nova Dieta"))
            .andExpect(jsonPath("$.padrao").value(false));
    }

    @Test
    @DisplayName("Deve adicionar dieta à rotina")
    void deveAdicionarDietaARotina() throws Exception {
        // Arrange
        doNothing().when(dietaService).adicionarDietaAoUsuario(any(UUID.class), eq(DIETA_ID));

        // Act & Assert
        mockMvc.perform(post("/api/diet/dietas/" + DIETA_ID + "/adicionar")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());

        verify(dietaService, times(1)).adicionarDietaAoUsuario(any(UUID.class), eq(DIETA_ID));
    }

    @Test
    @DisplayName("Deve remover dieta da rotina")
    void deveRemoverDietaDaRotina() throws Exception {
        // Arrange
        doNothing().when(dietaService).removerDietaDoUsuario(any(UUID.class), eq(DIETA_ID));

        // Act & Assert
        mockMvc.perform(delete("/api/diet/dietas/" + DIETA_ID + "/remover")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        verify(dietaService, times(1)).removerDietaDoUsuario(any(UUID.class), eq(DIETA_ID));
    }

    @Test
    @DisplayName("Deve deletar dieta personalizada")
    void deveDeletarDietaPersonalizada() throws Exception {
        // Arrange
        doNothing().when(dietaService).deletar(eq(DIETA_ID), any(UUID.class));

        // Act & Assert
        mockMvc.perform(delete("/api/diet/dietas/" + DIETA_ID)
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        verify(dietaService, times(1)).deletar(eq(DIETA_ID), any(UUID.class));
    }
}
