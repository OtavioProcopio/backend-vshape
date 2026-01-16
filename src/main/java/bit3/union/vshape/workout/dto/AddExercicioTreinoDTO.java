package bit3.union.vshape.workout.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

/**
 * DTO para adicionar um exercício ao treino com suas configurações.
 */
public record AddExercicioTreinoDTO(
    @NotNull(message = "ID do exercício é obrigatório")
    UUID exercicioId,

    @NotNull(message = "Ordem é obrigatória")
    @Min(value = 1, message = "Ordem deve ser maior ou igual a 1")
    Integer ordem,

    @NotNull(message = "Número de séries é obrigatório")
    @Min(value = 1, message = "Número de séries deve ser maior ou igual a 1")
    Integer series,

    @NotNull(message = "Número de repetições é obrigatório")
    @Min(value = 1, message = "Número de repetições deve ser maior ou igual a 1")
    Integer repeticoes,

    @Min(value = 0, message = "Carga deve ser maior ou igual a 0")
    Double cargaKg,

    @Min(value = 0, message = "Descanso deve ser maior ou igual a 0")
    Integer descansoSegundos,

    String observacoes
) {
}
