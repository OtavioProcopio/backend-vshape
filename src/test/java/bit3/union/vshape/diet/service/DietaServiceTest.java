package bit3.union.vshape.diet.service;

import bit3.union.vshape.diet.domain.Dieta;
import bit3.union.vshape.diet.domain.UsuarioDieta;
import bit3.union.vshape.diet.dto.CreateDietaDTO;
import bit3.union.vshape.diet.dto.DietaResponseDTO;
import bit3.union.vshape.diet.dto.DietaSummaryDTO;
import bit3.union.vshape.diet.dto.UpdateDietaDTO;
import bit3.union.vshape.diet.exception.DietaNotFoundException;
import bit3.union.vshape.diet.repository.DietaRepository;
import bit3.union.vshape.diet.repository.UsuarioDietaRepository;
import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.shared.exception.UserNotFoundException;
import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para DietaService.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("DietaService - Testes Unitários")
class DietaServiceTest {

    @Mock
    private DietaRepository dietaRepository;

    @Mock
    private UsuarioDietaRepository usuarioDietaRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private DietaService dietaService;

    private User usuario;
    private Dieta dietaPadrao;
    private Dieta dietaPersonalizada;
    private UUID userId;
    private UUID dietaId;

    @BeforeEach
    void setUp() {
        userId = UUID.randomUUID();
        dietaId = UUID.randomUUID();

        usuario = new User();
        usuario.setId(userId);
        usuario.setEmail("test@example.com");

        dietaPadrao = Dieta.builder()
            .id(dietaId)
            .nome("Dieta Padrão")
            .descricao("Dieta padrão do sistema")
            .objetivo(UserGoalType.HIPERTROFIA)
            .caloriasTotais(3000)
            .proteinaTotalGramas(200.0)
            .carboidratoTotalGramas(350.0)
            .gorduraTotalGramas(80.0)
            .padrao(true)
            .refeicoes(new ArrayList<>())
            .build();

        dietaPersonalizada = Dieta.builder()
            .id(UUID.randomUUID())
            .nome("Minha Dieta")
            .descricao("Dieta personalizada")
            .objetivo(UserGoalType.PERFORMANCE)
            .caloriasTotais(2500)
            .proteinaTotalGramas(180.0)
            .carboidratoTotalGramas(250.0)
            .gorduraTotalGramas(70.0)
            .padrao(false)
            .usuario(usuario)
            .refeicoes(new ArrayList<>())
            .build();
    }

    @Test
    @DisplayName("Deve listar dietas padrão")
    void deveListarDietasPadroes() {
        // Arrange
        when(dietaRepository.findByPadraoTrue()).thenReturn(List.of(dietaPadrao));

        // Act
        List<DietaSummaryDTO> resultado = dietaService.listarDietasPadroes();

        // Assert
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).nome()).isEqualTo("Dieta Padrão");
        assertThat(resultado.get(0).padrao()).isTrue();
        verify(dietaRepository, times(1)).findByPadraoTrue();
    }

    @Test
    @DisplayName("Deve listar dietas padrão por objetivo")
    void deveListarDietasPadroesPorObjetivo() {
        // Arrange
        when(dietaRepository.findByPadraoTrueAndObjetivo(UserGoalType.HIPERTROFIA))
            .thenReturn(List.of(dietaPadrao));

        // Act
        List<DietaSummaryDTO> resultado = dietaService.listarDietasPadroesPorObjetivo(UserGoalType.HIPERTROFIA);

        // Assert
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).objetivo()).isEqualTo(UserGoalType.HIPERTROFIA);
        verify(dietaRepository, times(1)).findByPadraoTrueAndObjetivo(UserGoalType.HIPERTROFIA);
    }

    @Test
    @DisplayName("Deve listar dietas do usuário")
    void deveListarDietasDoUsuario() {
        // Arrange
        when(dietaRepository.findByUsuarioId(userId)).thenReturn(List.of(dietaPersonalizada));

        // Act
        List<DietaSummaryDTO> resultado = dietaService.listarDietasDoUsuario(userId);

        // Assert
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).padrao()).isFalse();
        verify(dietaRepository, times(1)).findByUsuarioId(userId);
    }

    @Test
    @DisplayName("Deve listar todas as dietas disponíveis")
    void deveListarTodasDisponiveis() {
        // Arrange
        when(dietaRepository.findByPadraoTrue()).thenReturn(List.of(dietaPadrao));
        when(dietaRepository.findByUsuarioId(userId)).thenReturn(List.of(dietaPersonalizada));

        // Act
        List<DietaSummaryDTO> resultado = dietaService.listarTodasDisponiveis(userId);

        // Assert
        assertThat(resultado).hasSize(2);
        verify(dietaRepository, times(1)).findByPadraoTrue();
        verify(dietaRepository, times(1)).findByUsuarioId(userId);
    }

    @Test
    @DisplayName("Deve buscar dieta por ID")
    void deveBuscarDietaPorId() {
        // Arrange
        when(dietaRepository.findById(dietaId)).thenReturn(Optional.of(dietaPadrao));

        // Act
        DietaResponseDTO resultado = dietaService.buscarPorId(dietaId);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.id()).isEqualTo(dietaId);
        assertThat(resultado.nome()).isEqualTo("Dieta Padrão");
        verify(dietaRepository, times(1)).findById(dietaId);
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar dieta inexistente")
    void deveLancarExcecaoAoBuscarDietaInexistente() {
        // Arrange
        when(dietaRepository.findById(dietaId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> dietaService.buscarPorId(dietaId))
            .isInstanceOf(DietaNotFoundException.class)
            .hasMessageContaining("Dieta não encontrada");
    }

    @Test
    @DisplayName("Deve criar dieta personalizada")
    void deveCriarDietaPersonalizada() {
        // Arrange
        CreateDietaDTO dto = new CreateDietaDTO(
            "Nova Dieta", "Descrição", UserGoalType.EMAGRECIMENTO,
            2000, 150.0, 200.0, 60.0, new ArrayList<>()
        );

        when(userRepository.findById(userId)).thenReturn(Optional.of(usuario));
        when(dietaRepository.save(any(Dieta.class))).thenAnswer(invocation -> {
            Dieta dieta = invocation.getArgument(0);
            dieta.setId(UUID.randomUUID());
            return dieta;
        });

        // Act
        DietaResponseDTO resultado = dietaService.criar(userId, dto);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.nome()).isEqualTo("Nova Dieta");
        assertThat(resultado.padrao()).isFalse();
        verify(userRepository, times(1)).findById(userId);
        verify(dietaRepository, times(1)).save(any(Dieta.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar dieta para usuário inexistente")
    void deveLancarExcecaoAoCriarDietaParaUsuarioInexistente() {
        // Arrange
        CreateDietaDTO dto = new CreateDietaDTO(
            "Nova Dieta", "Descrição", UserGoalType.EMAGRECIMENTO,
            2000, 150.0, 200.0, 60.0, new ArrayList<>()
        );

        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> dietaService.criar(userId, dto))
            .isInstanceOf(UserNotFoundException.class)
            .hasMessageContaining("Usuário não encontrado");
    }

    @Test
    @DisplayName("Deve atualizar dieta personalizada")
    void deveAtualizarDietaPersonalizada() {
        // Arrange
        UpdateDietaDTO dto = new UpdateDietaDTO(
            "Dieta Atualizada", "Nova descrição", UserGoalType.HIPERTROFIA,
            2800, 190.0, 300.0, 75.0, null
        );

        when(dietaRepository.findById(dietaPersonalizada.getId()))
            .thenReturn(Optional.of(dietaPersonalizada));
        when(dietaRepository.save(any(Dieta.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        DietaResponseDTO resultado = dietaService.atualizar(dietaPersonalizada.getId(), userId, dto);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.nome()).isEqualTo("Dieta Atualizada");
        verify(dietaRepository, times(1)).save(any(Dieta.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar atualizar dieta padrão")
    void deveLancarExcecaoAoTentarAtualizarDietaPadrao() {
        // Arrange
        UpdateDietaDTO dto = new UpdateDietaDTO(
            "Tentativa", null, null, null, null, null, null, null
        );

        when(dietaRepository.findById(dietaId)).thenReturn(Optional.of(dietaPadrao));

        // Act & Assert
        assertThatThrownBy(() -> dietaService.atualizar(dietaId, userId, dto))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Dietas padrão do sistema não podem ser editadas");
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar atualizar dieta de outro usuário")
    void deveLancarExcecaoAoTentarAtualizarDietaDeOutroUsuario() {
        // Arrange
        UpdateDietaDTO dto = new UpdateDietaDTO(
            "Tentativa", null, null, null, null, null, null, null
        );
        UUID outroUserId = UUID.randomUUID();

        when(dietaRepository.findById(dietaPersonalizada.getId()))
            .thenReturn(Optional.of(dietaPersonalizada));

        // Act & Assert
        assertThatThrownBy(() -> dietaService.atualizar(dietaPersonalizada.getId(), outroUserId, dto))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Usuário não tem permissão");
    }

    @Test
    @DisplayName("Deve deletar dieta personalizada")
    void deveDeletarDietaPersonalizada() {
        // Arrange
        when(dietaRepository.findById(dietaPersonalizada.getId()))
            .thenReturn(Optional.of(dietaPersonalizada));
        doNothing().when(dietaRepository).delete(any(Dieta.class));

        // Act
        dietaService.deletar(dietaPersonalizada.getId(), userId);

        // Assert
        verify(dietaRepository, times(1)).delete(dietaPersonalizada);
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar deletar dieta padrão")
    void deveLancarExcecaoAoTentarDeletarDietaPadrao() {
        // Arrange
        when(dietaRepository.findById(dietaId)).thenReturn(Optional.of(dietaPadrao));

        // Act & Assert
        assertThatThrownBy(() -> dietaService.deletar(dietaId, userId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Dietas padrão do sistema não podem ser deletadas");
    }

    @Test
    @DisplayName("Deve adicionar dieta à rotina do usuário")
    void deveAdicionarDietaARotina() {
        // Arrange
        when(userRepository.findById(userId)).thenReturn(Optional.of(usuario));
        when(dietaRepository.findById(dietaId)).thenReturn(Optional.of(dietaPadrao));
        when(usuarioDietaRepository.findByUsuarioIdAndDietaId(userId, dietaId))
            .thenReturn(Optional.empty());
        when(usuarioDietaRepository.save(any(UsuarioDieta.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        dietaService.adicionarDietaAoUsuario(userId, dietaId);

        // Assert
        verify(usuarioDietaRepository, times(1)).save(any(UsuarioDieta.class));
    }

    @Test
    @DisplayName("Deve reativar dieta existente na rotina ao adicionar novamente")
    void deveReativarDietaExistenteAoAdicionarNovamente() {
        // Arrange
        UsuarioDieta usuarioDietaExistente = UsuarioDieta.builder()
            .id(UUID.randomUUID())
            .usuario(usuario)
            .dieta(dietaPadrao)
            .ativa(false)
            .build();

        when(userRepository.findById(userId)).thenReturn(Optional.of(usuario));
        when(dietaRepository.findById(dietaId)).thenReturn(Optional.of(dietaPadrao));
        when(usuarioDietaRepository.findByUsuarioIdAndDietaId(userId, dietaId))
            .thenReturn(Optional.of(usuarioDietaExistente));
        when(usuarioDietaRepository.save(any(UsuarioDieta.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        dietaService.adicionarDietaAoUsuario(userId, dietaId);

        // Assert
        assertThat(usuarioDietaExistente.getAtiva()).isTrue();
        verify(usuarioDietaRepository, times(1)).desativarDietasAtivas(userId);
        verify(usuarioDietaRepository, times(1)).save(usuarioDietaExistente);
    }

    @Test
    @DisplayName("Deve remover dieta da rotina do usuário")
    void deveRemoverDietaDaRotina() {
        // Arrange
        UsuarioDieta usuarioDieta = UsuarioDieta.builder()
            .id(UUID.randomUUID())
            .usuario(usuario)
            .dieta(dietaPadrao)
            .ativa(true)
            .build();

        when(usuarioDietaRepository.findByUsuarioIdAndDietaId(userId, dietaId))
            .thenReturn(Optional.of(usuarioDieta));
        doNothing().when(usuarioDietaRepository).delete(any(UsuarioDieta.class));

        // Act
        dietaService.removerDietaDoUsuario(userId, dietaId);

        // Assert
        verify(usuarioDietaRepository, times(1)).delete(usuarioDieta);
    }

    @Test
    @DisplayName("Deve lançar exceção ao remover dieta não existente na rotina")
    void deveLancarExcecaoAoRemoverDietaNaoExistente() {
        // Arrange
        when(usuarioDietaRepository.findByUsuarioIdAndDietaId(userId, dietaId))
            .thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> dietaService.removerDietaDoUsuario(userId, dietaId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("não está na rotina");
    }

    @Test
    @DisplayName("Deve listar dietas ativas do usuário")
    void deveListarDietasAtivas() {
        // Arrange
        UsuarioDieta usuarioDieta = UsuarioDieta.builder()
            .id(UUID.randomUUID())
            .usuario(usuario)
            .dieta(dietaPadrao)
            .ativa(true)
            .build();

        when(usuarioDietaRepository.findByUsuarioIdAndAtivaTrue(userId))
            .thenReturn(List.of(usuarioDieta));

        // Act
        List<DietaSummaryDTO> resultado = dietaService.listarDietasAtivasDoUsuario(userId);

        // Assert
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).nome()).isEqualTo("Dieta Padrão");
    }
}
