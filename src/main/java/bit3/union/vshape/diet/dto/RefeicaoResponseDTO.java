package bit3.union.vshape.diet.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * DTO de resposta contendo dados completos de uma refeição.
 */
public record RefeicaoResponseDTO(
    UUID id,
    String nome,
    String descricao,
    String horarioSugerido,
    String observacoes,
    Boolean padrao,
    List<AlimentoRefeicaoDTO> alimentos,
    Integer caloriasTotais,
    Double proteinaTotalGramas,
    Double carboidratoTotalGramas,
    Double gorduraTotalGramas,
    LocalDateTime criadaEm
) {
}
