package bit3.union.vshape.workout.dto;

import java.util.UUID;

/**
 * DTO de resposta contendo dados completos de um exercício.
 */
public record ExercicioResponseDTO(
    UUID id,
    String nome,
    String musculoAlvo,
    String musculoSecundario,
    String equipamento,
    String observacoes,
    Boolean padrao
) {
}
