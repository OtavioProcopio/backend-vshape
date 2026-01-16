package bit3.union.vshape.diet.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * DTO representando uma refeição dentro de uma dieta com sua ordem.
 */
public record RefeicaoDietaDTO(
    @NotNull(message = "Ordem é obrigatória")
    @Min(value = 1, message = "Ordem deve ser maior ou igual a 1")
    Integer ordem,

    RefeicaoResponseDTO refeicao
) {
}
