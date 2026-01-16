package bit3.union.vshape.diet.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * DTO para registrar adesão à dieta.
 */
public record RegistrarAdesaoDietaDTO(
    @NotNull(message = "Data da adesão é obrigatória")
    LocalDate dataAdesao,

    @NotNull(message = "Campo 'seguiuDieta' é obrigatório")
    Boolean seguiuDieta,

    @Min(value = 0, message = "Refeições feitas não pode ser negativo")
    Integer refeicoesFeitasConforme,

    @Min(value = 0, message = "Total de refeições planejadas não pode ser negativo")
    Integer totalRefeicoesPlanejadas,

    @Size(max = 1000, message = "Observações devem ter no máximo 1000 caracteres")
    String observacoes,

    @Min(value = 1, message = "Sensação deve ser entre 1 e 5")
    @Max(value = 5, message = "Sensação deve ser entre 1 e 5")
    Integer sensacao
) {
}
