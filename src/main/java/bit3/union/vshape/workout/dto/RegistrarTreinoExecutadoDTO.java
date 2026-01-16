package bit3.union.vshape.workout.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

/**
 * DTO para registrar um treino executado.
 */
public record RegistrarTreinoExecutadoDTO(
    UUID treinoPrescritoId,

    @NotNull(message = "Data de execução é obrigatória")
    LocalDate dataExecucao,

    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    String descricao,

    @NotNull(message = "Duração é obrigatória")
    @Min(value = 1, message = "Duração deve ser maior que 0")
    @Max(value = 300, message = "Duração deve ser menor que 300 minutos")
    Integer duracaoMinutos,

    @Min(value = 1, message = "Sensação deve ser entre 1 e 5")
    @Max(value = 5, message = "Sensação deve ser entre 1 e 5")
    Integer sensacao,

    @Size(max = 1000, message = "Observações devem ter no máximo 1000 caracteres")
    String observacoes,

    Boolean completouIntegral
) {
}
