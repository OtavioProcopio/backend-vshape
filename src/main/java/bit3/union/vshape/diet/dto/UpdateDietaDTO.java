package bit3.union.vshape.diet.dto;

import bit3.union.vshape.shared.enums.UserGoalType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * DTO para atualização de uma dieta existente.
 */
public record UpdateDietaDTO(
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    String nome,

    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    String descricao,

    UserGoalType objetivo,

    @Min(value = 0, message = "Calorias devem ser maior ou igual a 0")
    Integer caloriasTotais,

    @Min(value = 0, message = "Proteína deve ser maior ou igual a 0")
    Double proteinaTotalGramas,

    @Min(value = 0, message = "Carboidrato deve ser maior ou igual a 0")
    Double carboidratoTotalGramas,

    @Min(value = 0, message = "Gordura deve ser maior ou igual a 0")
    Double gorduraTotalGramas,

    @Valid
    List<CreateRefeicaoComOrdemDTO> refeicoes
) {
}
