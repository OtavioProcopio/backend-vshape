package bit3.union.vshape.diet.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO de resposta com dados de adesão à dieta.
 */
public record AdesaoDietaResponseDTO(
    UUID id,
    UUID userId,
    UUID dietaId,
    String dietaNome,
    LocalDate dataAdesao,
    Boolean seguiuDieta,
    Integer percentualAdesao,
    Integer refeicoesFeitasConforme,
    Integer totalRefeicoesPlanejadas,
    String observacoes,
    Integer sensacao,
    LocalDateTime registradoEm
) {
}
