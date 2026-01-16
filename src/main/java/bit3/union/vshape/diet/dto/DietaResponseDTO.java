package bit3.union.vshape.diet.dto;

import bit3.union.vshape.shared.enums.UserGoalType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * DTO de resposta contendo dados completos de uma dieta.
 */
public record DietaResponseDTO(
    UUID id,
    String nome,
    String descricao,
    UserGoalType objetivo,
    Integer caloriasTotais,
    Double proteinaTotalGramas,
    Double carboidratoTotalGramas,
    Double gorduraTotalGramas,
    Boolean padrao,
    UUID usuarioId,
    List<RefeicaoDietaDTO> refeicoes,
    LocalDateTime criadaEm,
    LocalDateTime atualizadaEm
) {
}
