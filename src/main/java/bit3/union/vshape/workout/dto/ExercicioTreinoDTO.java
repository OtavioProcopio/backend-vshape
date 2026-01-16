package bit3.union.vshape.workout.dto;

import java.util.UUID;

/**
 * DTO representando um exercício dentro de um treino com suas configurações.
 */
public record ExercicioTreinoDTO(
    UUID exercicioId,
    String nomeExercicio,
    String musculoAlvo,
    Integer ordem,
    Integer series,
    Integer repeticoes,
    Double cargaKg,
    Integer descansoSegundos,
    String observacoes
) {
}
