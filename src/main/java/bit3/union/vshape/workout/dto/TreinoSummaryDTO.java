package bit3.union.vshape.workout.dto;

import bit3.union.vshape.shared.enums.UserGoalType;

import java.util.UUID;

/**
 * DTO de resposta resumido de um treino (usado em listagens).
 */
public record TreinoSummaryDTO(
    UUID id,
    String nome,
    String descricao,
    UserGoalType objetivo,
    Boolean padrao,
    Integer quantidadeExercicios
) {
}
