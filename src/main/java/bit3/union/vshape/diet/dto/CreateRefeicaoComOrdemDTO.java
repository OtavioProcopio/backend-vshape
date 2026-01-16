package bit3.union.vshape.diet.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * DTO para criar uma refeição com sua ordem na dieta.
 */
public record CreateRefeicaoComOrdemDTO(
    @NotNull(message = "Ordem é obrigatória")
    @Min(value = 1, message = "Ordem deve ser maior ou igual a 1")
    Integer ordem,

    @Valid
    @NotNull(message = "Dados da refeição são obrigatórios")
    CreateRefeicaoDTO refeicao
) {
}
