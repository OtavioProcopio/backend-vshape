package bit3.union.vshape.diet.dto;

import bit3.union.vshape.shared.enums.UserGoalType;

import java.util.UUID;

/**
 * DTO de resposta resumido de uma dieta (usado em listagens).
 */
public record DietaSummaryDTO(
    UUID id,
    String nome,
    String descricao,
    UserGoalType objetivo,
    Integer caloriasTotais,
    Boolean padrao,
    Integer quantidadeRefeicoes
) {
}
