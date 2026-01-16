package bit3.union.vshape.workout.dto;

import bit3.union.vshape.shared.enums.UserGoalType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * DTO de resposta contendo dados completos de um treino.
 */
public record TreinoResponseDTO(
    UUID id,
    String nome,
    String descricao,
    UserGoalType objetivo,
    Boolean padrao,
    UUID usuarioId,
    List<ExercicioTreinoDTO> exercicios,
    LocalDateTime criadoEm,
    LocalDateTime atualizadoEm
) {
}
