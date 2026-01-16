package bit3.union.vshape.diet.dto;

import bit3.union.vshape.shared.enums.UserGoalType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * DTO para criação de uma nova dieta personalizada.
 */
public record CreateDietaDTO(
    @NotBlank(message = "Nome da dieta é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    String nome,

    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    String descricao,

    @NotNull(message = "Objetivo é obrigatório")
    UserGoalType objetivo,

    @NotNull(message = "Calorias totais são obrigatórias")
    @Min(value = 0, message = "Calorias devem ser maior ou igual a 0")
    Integer caloriasTotais,

    @NotNull(message = "Proteína total é obrigatória")
    @Min(value = 0, message = "Proteína deve ser maior ou igual a 0")
    Double proteinaTotalGramas,

    @NotNull(message = "Carboidrato total é obrigatório")
    @Min(value = 0, message = "Carboidrato deve ser maior ou igual a 0")
    Double carboidratoTotalGramas,

    @NotNull(message = "Gordura total é obrigatória")
    @Min(value = 0, message = "Gordura deve ser maior ou igual a 0")
    Double gorduraTotalGramas,

    @Valid
    List<CreateRefeicaoComOrdemDTO> refeicoes
) {
}
