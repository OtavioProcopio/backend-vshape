package bit3.union.vshape.diet.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para criação de uma nova refeição.
 */
public record CreateRefeicaoDTO(
    @NotBlank(message = "Nome da refeição é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    String nome,

    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    String descricao,

    @Size(max = 10, message = "Horário deve ter no máximo 10 caracteres")
    String horarioSugerido,

    @Size(max = 500, message = "Observações devem ter no máximo 500 caracteres")
    String observacoes
) {
}
