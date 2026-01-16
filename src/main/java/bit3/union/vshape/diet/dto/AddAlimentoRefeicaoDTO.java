package bit3.union.vshape.diet.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

/**
 * DTO para adicionar um alimento a uma refeição.
 */
public record AddAlimentoRefeicaoDTO(
    @NotNull(message = "ID do alimento é obrigatório")
    UUID alimentoId,

    @NotNull(message = "Quantidade em gramas é obrigatória")
    @Min(value = 1, message = "Quantidade deve ser maior ou igual a 1")
    Integer quantidadeGramas
) {
}
