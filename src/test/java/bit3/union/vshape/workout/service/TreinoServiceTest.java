package bit3.union.vshape.workout.service;

import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.shared.exception.UserNotFoundException;
import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.repository.UserRepository;
import bit3.union.vshape.workout.domain.Exercicio;
import bit3.union.vshape.workout.domain.Treino;
import bit3.union.vshape.workout.domain.UsuarioTreino;
import bit3.union.vshape.workout.dto.*;
import bit3.union.vshape.workout.exception.TreinoNotFoundException;
import bit3.union.vshape.workout.repository.TreinoRepository;
import bit3.union.vshape.workout.repository.UsuarioTreinoRepository;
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
 * Testes unitários para TreinoService.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("TreinoService - Testes Unitários")
class TreinoServiceTest {

    @Mock
    private TreinoRepository treinoRepository;

    @Mock
    private UsuarioTreinoRepository usuarioTreinoRepository;

    @Mock
    private ExercicioService exercicioService;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private TreinoService treinoService;

    private User usuario;
    private Treino treinoPadrao;
    private Treino treinoPersonalizado;
    private Exercicio exercicio;
    private UUID userId;
    private UUID treinoId;
    private UUID exercicioId;

    @BeforeEach
    void setUp() {
        userId = UUID.randomUUID();
        treinoId = UUID.randomUUID();
        exercicioId = UUID.randomUUID();

        usuario = new User();
        usuario.setId(userId);
        usuario.setEmail("test@example.com");

        exercicio = Exercicio.builder()
            .id(exercicioId)
            .nome("Supino Reto")
            .musculoAlvo("Peito")
            .equipamento("Barra")
            .build();

        treinoPadrao = Treino.builder()
            .id(treinoId)
            .nome("Treino Padrão")
            .descricao("Treino padrão do sistema")
            .objetivo(UserGoalType.HIPERTROFIA)
            .padrao(true)
            .exercicios(new ArrayList<>())
            .build();

        treinoPersonalizado = Treino.builder()
            .id(UUID.randomUUID())
            .nome("Meu Treino")
            .descricao("Treino personalizado")
            .objetivo(UserGoalType.PERFORMANCE)
            .padrao(false)
            .usuario(usuario)
            .exercicios(new ArrayList<>())
            .build();
    }

    @Test
    @DisplayName("Deve listar treinos padrão")
    void deveListarTreinosPadroes() {
        // Arrange
        when(treinoRepository.findByPadraoTrue()).thenReturn(List.of(treinoPadrao));

        // Act
        List<TreinoSummaryDTO> resultado = treinoService.listarTreinosPadroes();

        // Assert
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).nome()).isEqualTo("Treino Padrão");
        assertThat(resultado.get(0).padrao()).isTrue();
        verify(treinoRepository, times(1)).findByPadraoTrue();
    }

    @Test
    @DisplayName("Deve listar treinos padrão por objetivo")
    void deveListarTreinosPadroesPorObjetivo() {
        // Arrange
        when(treinoRepository.findByPadraoTrueAndObjetivo(UserGoalType.HIPERTROFIA))
            .thenReturn(List.of(treinoPadrao));

        // Act
        List<TreinoSummaryDTO> resultado = treinoService.listarTreinosPadroesPorObjetivo(UserGoalType.HIPERTROFIA);

        // Assert
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).objetivo()).isEqualTo(UserGoalType.HIPERTROFIA);
        verify(treinoRepository, times(1)).findByPadraoTrueAndObjetivo(UserGoalType.HIPERTROFIA);
    }

    @Test
    @DisplayName("Deve listar treinos do usuário")
    void deveListarTreinosDoUsuario() {
        // Arrange
        when(treinoRepository.findByUsuarioId(userId)).thenReturn(List.of(treinoPersonalizado));

        // Act
        List<TreinoSummaryDTO> resultado = treinoService.listarTreinosDoUsuario(userId);

        // Assert
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).padrao()).isFalse();
        verify(treinoRepository, times(1)).findByUsuarioId(userId);
    }

    @Test
    @DisplayName("Deve listar todos os treinos disponíveis")
    void deveListarTodosDisponiveis() {
        // Arrange
        when(treinoRepository.findByPadraoTrue()).thenReturn(List.of(treinoPadrao));
        when(treinoRepository.findByUsuarioId(userId)).thenReturn(List.of(treinoPersonalizado));

        // Act
        List<TreinoSummaryDTO> resultado = treinoService.listarTodosDisponiveis(userId);

        // Assert
        assertThat(resultado).hasSize(2);
        verify(treinoRepository, times(1)).findByPadraoTrue();
        verify(treinoRepository, times(1)).findByUsuarioId(userId);
    }

    @Test
    @DisplayName("Deve buscar treino por ID")
    void deveBuscarTreinoPorId() {
        // Arrange
        when(treinoRepository.findById(treinoId)).thenReturn(Optional.of(treinoPadrao));

        // Act
        TreinoResponseDTO resultado = treinoService.buscarPorId(treinoId);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.id()).isEqualTo(treinoId);
        assertThat(resultado.nome()).isEqualTo("Treino Padrão");
        verify(treinoRepository, times(1)).findById(treinoId);
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar treino inexistente")
    void deveLancarExcecaoAoBuscarTreinoInexistente() {
        // Arrange
        when(treinoRepository.findById(treinoId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> treinoService.buscarPorId(treinoId))
            .isInstanceOf(TreinoNotFoundException.class)
            .hasMessageContaining("Treino não encontrado");
    }

    @Test
    @DisplayName("Deve criar treino personalizado")
    void deveCriarTreinoPersonalizado() {
        // Arrange
        AddExercicioTreinoDTO exercicioDTO = new AddExercicioTreinoDTO(
            exercicioId, 1, 4, 12, 100.0, 60, "Manter postura"
        );

        CreateTreinoDTO dto = new CreateTreinoDTO(
            "Novo Treino", "Descrição", UserGoalType.EMAGRECIMENTO,
            List.of(exercicioDTO)
        );

        when(userRepository.findById(userId)).thenReturn(Optional.of(usuario));
        when(exercicioService.buscarEntidadePorId(exercicioId)).thenReturn(exercicio);
        when(treinoRepository.save(any(Treino.class))).thenAnswer(invocation -> {
            Treino treino = invocation.getArgument(0);
            treino.setId(UUID.randomUUID());
            return treino;
        });

        // Act
        TreinoResponseDTO resultado = treinoService.criar(userId, dto);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.nome()).isEqualTo("Novo Treino");
        assertThat(resultado.padrao()).isFalse();
        assertThat(resultado.exercicios()).hasSize(1);
        verify(userRepository, times(1)).findById(userId);
        verify(treinoRepository, times(1)).save(any(Treino.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar treino para usuário inexistente")
    void deveLancarExcecaoAoCriarTreinoParaUsuarioInexistente() {
        // Arrange
        CreateTreinoDTO dto = new CreateTreinoDTO(
            "Novo Treino", "Descrição", UserGoalType.EMAGRECIMENTO,
            new ArrayList<>()
        );

        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> treinoService.criar(userId, dto))
            .isInstanceOf(UserNotFoundException.class)
            .hasMessageContaining("Usuário não encontrado");
    }

    @Test
    @DisplayName("Deve atualizar treino personalizado")
    void deveAtualizarTreinoPersonalizado() {
        // Arrange
        UpdateTreinoDTO dto = new UpdateTreinoDTO(
            "Treino Atualizado", "Nova descrição", UserGoalType.HIPERTROFIA, null
        );

        when(treinoRepository.findById(treinoPersonalizado.getId()))
            .thenReturn(Optional.of(treinoPersonalizado));
        when(treinoRepository.save(any(Treino.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        TreinoResponseDTO resultado = treinoService.atualizar(treinoPersonalizado.getId(), userId, dto);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.nome()).isEqualTo("Treino Atualizado");
        verify(treinoRepository, times(1)).save(any(Treino.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar atualizar treino padrão")
    void deveLancarExcecaoAoTentarAtualizarTreinoPadrao() {
        // Arrange
        UpdateTreinoDTO dto = new UpdateTreinoDTO(
            "Tentativa", null, null, null
        );

        when(treinoRepository.findById(treinoId)).thenReturn(Optional.of(treinoPadrao));

        // Act & Assert
        assertThatThrownBy(() -> treinoService.atualizar(treinoId, userId, dto))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Treinos padrão do sistema não podem ser editados");
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar atualizar treino de outro usuário")
    void deveLancarExcecaoAoTentarAtualizarTreinoDeOutroUsuario() {
        // Arrange
        UpdateTreinoDTO dto = new UpdateTreinoDTO(
            "Tentativa", null, null, null
        );
        UUID outroUserId = UUID.randomUUID();

        when(treinoRepository.findById(treinoPersonalizado.getId()))
            .thenReturn(Optional.of(treinoPersonalizado));

        // Act & Assert
        assertThatThrownBy(() -> treinoService.atualizar(treinoPersonalizado.getId(), outroUserId, dto))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Usuário não tem permissão");
    }

    @Test
    @DisplayName("Deve deletar treino personalizado")
    void deveDeletarTreinoPersonalizado() {
        // Arrange
        when(treinoRepository.findById(treinoPersonalizado.getId()))
            .thenReturn(Optional.of(treinoPersonalizado));
        doNothing().when(treinoRepository).delete(any(Treino.class));

        // Act
        treinoService.deletar(treinoPersonalizado.getId(), userId);

        // Assert
        verify(treinoRepository, times(1)).delete(treinoPersonalizado);
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar deletar treino padrão")
    void deveLancarExcecaoAoTentarDeletarTreinoPadrao() {
        // Arrange
        when(treinoRepository.findById(treinoId)).thenReturn(Optional.of(treinoPadrao));

        // Act & Assert
        assertThatThrownBy(() -> treinoService.deletar(treinoId, userId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Treinos padrão do sistema não podem ser deletados");
    }

    @Test
    @DisplayName("Deve adicionar treino à rotina do usuário")
    void deveAdicionarTreinoARotina() {
        // Arrange
        when(userRepository.findById(userId)).thenReturn(Optional.of(usuario));
        when(treinoRepository.findById(treinoId)).thenReturn(Optional.of(treinoPadrao));
        when(usuarioTreinoRepository.findByUsuarioIdAndTreinoId(userId, treinoId))
            .thenReturn(Optional.empty());
        when(usuarioTreinoRepository.save(any(UsuarioTreino.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        treinoService.adicionarTreinoAoUsuario(userId, treinoId);

        // Assert
        verify(usuarioTreinoRepository, times(1)).save(any(UsuarioTreino.class));
    }

    @Test
    @DisplayName("Deve reativar treino existente na rotina ao adicionar novamente")
    void deveReativarTreinoExistenteAoAdicionarNovamente() {
        // Arrange
        UsuarioTreino usuarioTreinoExistente = UsuarioTreino.builder()
            .id(UUID.randomUUID())
            .usuario(usuario)
            .treino(treinoPadrao)
            .ativo(false)
            .build();

        when(userRepository.findById(userId)).thenReturn(Optional.of(usuario));
        when(treinoRepository.findById(treinoId)).thenReturn(Optional.of(treinoPadrao));
        when(usuarioTreinoRepository.findByUsuarioIdAndTreinoId(userId, treinoId))
            .thenReturn(Optional.of(usuarioTreinoExistente));
        when(usuarioTreinoRepository.save(any(UsuarioTreino.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        treinoService.adicionarTreinoAoUsuario(userId, treinoId);

        // Assert
        assertThat(usuarioTreinoExistente.getAtivo()).isTrue();
        verify(usuarioTreinoRepository, times(1)).desativarTreinosAtivos(userId);
        verify(usuarioTreinoRepository, times(1)).save(usuarioTreinoExistente);
    }

    @Test
    @DisplayName("Deve remover treino da rotina do usuário")
    void deveRemoverTreinoDaRotina() {
        // Arrange
        UsuarioTreino usuarioTreino = UsuarioTreino.builder()
            .id(UUID.randomUUID())
            .usuario(usuario)
            .treino(treinoPadrao)
            .ativo(true)
            .build();

        when(usuarioTreinoRepository.findByUsuarioIdAndTreinoId(userId, treinoId))
            .thenReturn(Optional.of(usuarioTreino));
        doNothing().when(usuarioTreinoRepository).delete(any(UsuarioTreino.class));

        // Act
        treinoService.removerTreinoDoUsuario(userId, treinoId);

        // Assert
        verify(usuarioTreinoRepository, times(1)).delete(usuarioTreino);
    }

    @Test
    @DisplayName("Deve lançar exceção ao remover treino não existente na rotina")
    void deveLancarExcecaoAoRemoverTreinoNaoExistente() {
        // Arrange
        when(usuarioTreinoRepository.findByUsuarioIdAndTreinoId(userId, treinoId))
            .thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> treinoService.removerTreinoDoUsuario(userId, treinoId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("não está na rotina");
    }

    @Test
    @DisplayName("Deve listar treinos ativos do usuário")
    void deveListarTreinosAtivos() {
        // Arrange
        UsuarioTreino usuarioTreino = UsuarioTreino.builder()
            .id(UUID.randomUUID())
            .usuario(usuario)
            .treino(treinoPadrao)
            .ativo(true)
            .build();

        when(usuarioTreinoRepository.findByUsuarioIdAndAtivoTrue(userId))
            .thenReturn(List.of(usuarioTreino));

        // Act
        List<TreinoSummaryDTO> resultado = treinoService.listarTreinosAtivosDoUsuario(userId);

        // Assert
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).nome()).isEqualTo("Treino Padrão");
    }
}
