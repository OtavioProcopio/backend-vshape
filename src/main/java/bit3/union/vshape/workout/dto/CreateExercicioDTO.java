package bit3.union.vshape.workout.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para criação de um novo exercício personalizado.
 */
public record CreateExercicioDTO(
    @NotBlank(message = "Nome do exercício é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    String nome,

    @NotBlank(message = "Músculo alvo é obrigatório")
    @Size(max = 50, message = "Músculo alvo deve ter no máximo 50 caracteres")
    String musculoAlvo,

    @Size(max = 50, message = "Músculo secundário deve ter no máximo 50 caracteres")
    String musculoSecundario,

    @NotBlank(message = "Equipamento é obrigatório")
    @Size(max = 50, message = "Equipamento deve ter no máximo 50 caracteres")
    String equipamento,

    @Size(max = 500, message = "Observações devem ter no máximo 500 caracteres")
    String observacoes
) {
}
