package bit3.union.vshape.workout.controller;

import bit3.union.vshape.auth.security.AuthenticatedUser;
import bit3.union.vshape.auth.security.JwtAuthenticationFilter;
import bit3.union.vshape.auth.security.PremiumAccessAspect;
import bit3.union.vshape.auth.service.JwtService;
import bit3.union.vshape.config.SecurityConfig;
import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.subscription.service.SubscriptionService;
import bit3.union.vshape.workout.dto.*;
import bit3.union.vshape.workout.exception.TreinoNotFoundException;
import bit3.union.vshape.workout.service.TreinoService;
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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TreinoController.class)
@Import({SecurityConfig.class, JwtAuthenticationFilter.class})
@DisplayName("TreinoController - Testes de Integração")
class TreinoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private TreinoService treinoService;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private SubscriptionService subscriptionService;

    @MockitoBean
    private PremiumAccessAspect premiumAccessAspect;

    private static final UUID USER_ID = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
    private static final UUID TREINO_ID = UUID.fromString("323e4567-e89b-12d3-a456-426614174000");

    private UsernamePasswordAuthenticationToken getAuthToken(UUID userId) {
        return new UsernamePasswordAuthenticationToken(
            new AuthenticatedUser(userId, "test@vshape.com"),
            null,
            Collections.emptyList()
        );
    }

    @Test
    @WithMockUser
    @DisplayName("Deve listar treinos padrão")
    void deveListarTreinosPadroes() throws Exception {
        // Arrange
        TreinoSummaryDTO treino = new TreinoSummaryDTO(
            UUID.randomUUID(),
            "Treino Hipertrofia",
            "Treino focado em hipertrofia",
            UserGoalType.HIPERTROFIA,
            true,
            5
        );

        when(treinoService.listarTreinosPadroes()).thenReturn(List.of(treino));

        // Act & Assert
        mockMvc.perform(get("/api/workout/treinos/padroes")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].nome").value("Treino Hipertrofia"))
            .andExpect(jsonPath("$[0].padrao").value(true))
            .andExpect(jsonPath("$[0].objetivo").value("HIPERTROFIA"));
    }

    @Test
    @WithMockUser
    @DisplayName("Deve listar treinos padrão por objetivo")
    void deveListarTreinosPadroesPorObjetivo() throws Exception {
        // Arrange
        TreinoSummaryDTO treino = new TreinoSummaryDTO(
            UUID.randomUUID(),
            "Treino Emagrecimento",
            "Treino focado em emagrecimento",
            UserGoalType.EMAGRECIMENTO,
            true,
            6
        );

        when(treinoService.listarTreinosPadroesPorObjetivo(UserGoalType.EMAGRECIMENTO))
            .thenReturn(List.of(treino));

        // Act & Assert
        mockMvc.perform(get("/api/workout/treinos/padroes/objetivo/EMAGRECIMENTO")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].objetivo").value("EMAGRECIMENTO"));
    }

    @Test
    @DisplayName("Deve retornar 403 quando não autenticado")
    void deveRetornar403QuandoNaoAutenticado() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/workout/treinos/padroes")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Deve listar todos os treinos disponíveis")
    void deveListarTodosDisponiveis() throws Exception {
        // Arrange
        TreinoSummaryDTO treino1 = new TreinoSummaryDTO(
            UUID.randomUUID(), "Treino Padrão", "Descrição",
            UserGoalType.HIPERTROFIA, true, 5
        );
        TreinoSummaryDTO treino2 = new TreinoSummaryDTO(
            UUID.randomUUID(), "Meu Treino", "Descrição",
            UserGoalType.PERFORMANCE, false, 6
        );

        when(treinoService.listarTodosDisponiveis(any(UUID.class)))
            .thenReturn(List.of(treino1, treino2));

        // Act & Assert
        mockMvc.perform(get("/api/workout/treinos")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("Deve listar meus treinos personalizados")
    void deveListarMeusTreinos() throws Exception {
        // Arrange
        TreinoSummaryDTO treino = new TreinoSummaryDTO(
            UUID.randomUUID(), "Meu Treino Custom", "Descrição",
            UserGoalType.PERFORMANCE, false, 4
        );

        when(treinoService.listarTreinosDoUsuario(any(UUID.class)))
            .thenReturn(List.of(treino));

        // Act & Assert
        mockMvc.perform(get("/api/workout/treinos/meus")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].padrao").value(false));
    }

    @Test
    @DisplayName("Deve listar treinos ativos")
    void deveListarTreinosAtivos() throws Exception {
        // Arrange
        TreinoSummaryDTO treino = new TreinoSummaryDTO(
            UUID.randomUUID(), "Treino Ativo", "Descrição",
            UserGoalType.EMAGRECIMENTO, true, 5
        );

        when(treinoService.listarTreinosAtivosDoUsuario(any(UUID.class)))
            .thenReturn(List.of(treino));

        // Act & Assert
        mockMvc.perform(get("/api/workout/treinos/ativos")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].nome").value("Treino Ativo"));
    }

    @Test
    @WithMockUser
    @DisplayName("Deve buscar treino por ID")
    void deveBuscarTreinoPorId() throws Exception {
        // Arrange
        TreinoResponseDTO treino = new TreinoResponseDTO(
            TREINO_ID, "Treino Completo", "Descrição detalhada",
            UserGoalType.HIPERTROFIA, true, null, new ArrayList<>(), null, null
        );

        when(treinoService.buscarPorId(TREINO_ID)).thenReturn(treino);

        // Act & Assert
        mockMvc.perform(get("/api/workout/treinos/" + TREINO_ID)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(TREINO_ID.toString()))
            .andExpect(jsonPath("$.nome").value("Treino Completo"));
    }

    @Test
    @WithMockUser
    @DisplayName("Deve retornar 404 ao buscar treino inexistente")
    void deveRetornar404AoBuscarTreinoInexistente() throws Exception {
        // Arrange
        when(treinoService.buscarPorId(any(UUID.class)))
            .thenThrow(new TreinoNotFoundException("Treino não encontrado"));

        // Act & Assert
        mockMvc.perform(get("/api/workout/treinos/" + TREINO_ID)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve criar treino personalizado")
    void deveCriarTreinoPersonalizado() throws Exception {
        // Arrange
        CreateTreinoDTO createDTO = new CreateTreinoDTO(
            "Novo Treino", "Descrição do novo treino",
            UserGoalType.HIPERTROFIA, new ArrayList<>()
        );

        TreinoResponseDTO responseDTO = new TreinoResponseDTO(
            UUID.randomUUID(), "Novo Treino", "Descrição do novo treino",
            UserGoalType.HIPERTROFIA, false, null, new ArrayList<>(), null, null
        );

        when(treinoService.criar(any(UUID.class), any(CreateTreinoDTO.class)))
            .thenReturn(responseDTO);

        // Act & Assert
        mockMvc.perform(post("/api/workout/treinos")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createDTO)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.nome").value("Novo Treino"))
            .andExpect(jsonPath("$.padrao").value(false));
    }

    @Test
    @DisplayName("Deve adicionar treino à rotina")
    void deveAdicionarTreinoARotina() throws Exception {
        // Arrange
        doNothing().when(treinoService).adicionarTreinoAoUsuario(any(UUID.class), eq(TREINO_ID));

        // Act & Assert
        mockMvc.perform(post("/api/workout/treinos/" + TREINO_ID + "/adicionar")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk());

        verify(treinoService, times(1)).adicionarTreinoAoUsuario(any(UUID.class), eq(TREINO_ID));
    }

    @Test
    @DisplayName("Deve remover treino da rotina")
    void deveRemoverTreinoDaRotina() throws Exception {
        // Arrange
        doNothing().when(treinoService).removerTreinoDoUsuario(any(UUID.class), eq(TREINO_ID));

        // Act & Assert
        mockMvc.perform(delete("/api/workout/treinos/" + TREINO_ID + "/remover")
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        verify(treinoService, times(1)).removerTreinoDoUsuario(any(UUID.class), eq(TREINO_ID));
    }

    @Test
    @DisplayName("Deve deletar treino personalizado")
    void deveDeletarTreinoPersonalizado() throws Exception {
        // Arrange
        doNothing().when(treinoService).deletar(eq(TREINO_ID), any(UUID.class));

        // Act & Assert
        mockMvc.perform(delete("/api/workout/treinos/" + TREINO_ID)
            .with(authentication(getAuthToken(USER_ID)))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        verify(treinoService, times(1)).deletar(eq(TREINO_ID), any(UUID.class));
    }
}
