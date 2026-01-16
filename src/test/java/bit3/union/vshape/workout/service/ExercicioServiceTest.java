package bit3.union.vshape.workout.service;

import bit3.union.vshape.workout.domain.Exercicio;
import bit3.union.vshape.workout.dto.CreateExercicioDTO;
import bit3.union.vshape.workout.dto.ExercicioResponseDTO;
import bit3.union.vshape.workout.exception.ExercicioNotFoundException;
import bit3.union.vshape.workout.repository.ExercicioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ExercicioService - Testes Unitários")
class ExercicioServiceTest {

    @Mock
    private ExercicioRepository exercicioRepository;

    @InjectMocks
    private ExercicioService exercicioService;

    private Exercicio exercicioPadrao;
    private Exercicio exercicioPersonalizado;
    private UUID exercicioId;

    @BeforeEach
    void setUp() {
        exercicioId = UUID.randomUUID();

        exercicioPadrao = Exercicio.builder()
            .id(exercicioId)
            .nome("Supino Reto")
            .musculoAlvo("Peitoral")
            .musculoSecundario("Tríceps")
            .equipamento("Barra")
            .observacoes("Manter escápulas retraídas")
            .padrao(true)
            .build();

        exercicioPersonalizado = Exercicio.builder()
            .id(UUID.randomUUID())
            .nome("Exercício Custom")
            .musculoAlvo("Peitoral")
            .equipamento("Halteres")
            .padrao(false)
            .build();
    }

    @Test
    @DisplayName("Deve listar todos os exercícios")
    void deveListarTodosExercicios() {
        // Arrange
        List<Exercicio> exercicios = Arrays.asList(exercicioPadrao, exercicioPersonalizado);
        when(exercicioRepository.findAll()).thenReturn(exercicios);

        // Act
        List<ExercicioResponseDTO> result = exercicioService.listarTodos();

        // Assert
        assertThat(result).hasSize(2);
        verify(exercicioRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve listar apenas exercícios padrão")
    void deveListarExerciciosPadroes() {
        // Arrange
        when(exercicioRepository.findByPadraoTrue()).thenReturn(List.of(exercicioPadrao));

        // Act
        List<ExercicioResponseDTO> result = exercicioService.listarPadroes();

        // Assert
        assertThat(result).hasSize(1);
        assertThat(result.get(0).padrao()).isTrue();
        verify(exercicioRepository, times(1)).findByPadraoTrue();
    }

    @Test
    @DisplayName("Deve buscar exercício por ID")
    void deveBuscarExercicioPorId() {
        // Arrange
        when(exercicioRepository.findById(exercicioId)).thenReturn(Optional.of(exercicioPadrao));

        // Act
        ExercicioResponseDTO result = exercicioService.buscarPorId(exercicioId);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.id()).isEqualTo(exercicioId);
        assertThat(result.nome()).isEqualTo("Supino Reto");
        verify(exercicioRepository, times(1)).findById(exercicioId);
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar exercício inexistente")
    void deveLancarExcecaoAoBuscarExercicioInexistente() {
        // Arrange
        UUID idInexistente = UUID.randomUUID();
        when(exercicioRepository.findById(idInexistente)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> exercicioService.buscarPorId(idInexistente))
            .isInstanceOf(ExercicioNotFoundException.class)
            .hasMessageContaining("Exercício não encontrado");
    }

    @Test
    @DisplayName("Deve criar um novo exercício personalizado")
    void deveCriarExercicioPersonalizado() {
        // Arrange
        CreateExercicioDTO dto = new CreateExercicioDTO(
            "Novo Exercício",
            "Peitoral",
            "Tríceps",
            "Halteres",
            "Observação teste"
        );

        Exercicio exercicioSalvo = Exercicio.builder()
            .id(UUID.randomUUID())
            .nome(dto.nome())
            .musculoAlvo(dto.musculoAlvo())
            .musculoSecundario(dto.musculoSecundario())
            .equipamento(dto.equipamento())
            .observacoes(dto.observacoes())
            .padrao(false)
            .build();

        when(exercicioRepository.save(any(Exercicio.class))).thenReturn(exercicioSalvo);

        // Act
        ExercicioResponseDTO result = exercicioService.criar(dto);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.nome()).isEqualTo("Novo Exercício");
        assertThat(result.padrao()).isFalse();
        verify(exercicioRepository, times(1)).save(any(Exercicio.class));
    }

    @Test
    @DisplayName("Deve buscar exercícios por músculo alvo")
    void deveBuscarExerciciosPorMusculoAlvo() {
        // Arrange
        when(exercicioRepository.findByMusculoAlvoIgnoreCase("Peitoral"))
            .thenReturn(List.of(exercicioPadrao, exercicioPersonalizado));

        // Act
        List<ExercicioResponseDTO> result = exercicioService.buscarPorMusculoAlvo("Peitoral");

        // Assert
        assertThat(result).hasSize(2);
        verify(exercicioRepository, times(1)).findByMusculoAlvoIgnoreCase("Peitoral");
    }

    @Test
    @DisplayName("Deve buscar exercícios por equipamento")
    void deveBuscarExerciciosPorEquipamento() {
        // Arrange
        when(exercicioRepository.findByEquipamentoIgnoreCase("Barra"))
            .thenReturn(List.of(exercicioPadrao));

        // Act
        List<ExercicioResponseDTO> result = exercicioService.buscarPorEquipamento("Barra");

        // Assert
        assertThat(result).hasSize(1);
        assertThat(result.get(0).equipamento()).isEqualTo("Barra");
        verify(exercicioRepository, times(1)).findByEquipamentoIgnoreCase("Barra");
    }

    @Test
    @DisplayName("Deve deletar exercício personalizado")
    void deveDeletarExercicioPersonalizado() {
        // Arrange
        UUID idPersonalizado = exercicioPersonalizado.getId();
        when(exercicioRepository.findById(idPersonalizado)).thenReturn(Optional.of(exercicioPersonalizado));

        // Act
        exercicioService.deletar(idPersonalizado);

        // Assert
        verify(exercicioRepository, times(1)).delete(exercicioPersonalizado);
    }

    @Test
    @DisplayName("Não deve deletar exercício padrão")
    void naoDeveDeletarExercicioPadrao() {
        // Arrange
        when(exercicioRepository.findById(exercicioId)).thenReturn(Optional.of(exercicioPadrao));

        // Act & Assert
        assertThatThrownBy(() -> exercicioService.deletar(exercicioId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Exercícios padrão do sistema não podem ser deletados");

        verify(exercicioRepository, never()).delete(any());
    }
}
