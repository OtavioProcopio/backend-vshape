package bit3.union.vshape.diet.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO para criação de um novo alimento.
 */
public record CreateAlimentoDTO(
    @NotBlank(message = "Nome do alimento é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    String nome,

    @NotNull(message = "Calorias por 100g são obrigatórias")
    @Min(value = 0, message = "Calorias devem ser maior ou igual a 0")
    Integer kcalPor100g,

    @NotNull(message = "Proteínas por 100g são obrigatórias")
    @Min(value = 0, message = "Proteínas devem ser maior ou igual a 0")
    Double proteinaPor100g,

    @NotNull(message = "Carboidratos por 100g são obrigatórios")
    @Min(value = 0, message = "Carboidratos devem ser maior ou igual a 0")
    Double carboidratoPor100g,

    @NotNull(message = "Gorduras por 100g são obrigatórias")
    @Min(value = 0, message = "Gorduras devem ser maior ou igual a 0")
    Double gorduraPor100g,

    @Size(max = 50, message = "Categoria deve ter no máximo 50 caracteres")
    String categoria
) {
}
