package bit3.union.vshape.workout.dto;

import bit3.union.vshape.shared.enums.UserGoalType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * DTO para atualização de um treino existente.
 */
public record UpdateTreinoDTO(
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    String nome,

    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    String descricao,

    UserGoalType objetivo,

    @Valid
    List<AddExercicioTreinoDTO> exercicios
) {
}
