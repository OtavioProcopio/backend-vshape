package bit3.union.vshape.diet.dto;

import java.util.UUID;

/**
 * DTO que representa um alimento dentro de uma refeição com quantidade.
 */
public record AlimentoRefeicaoDTO(
    UUID id,
    UUID alimentoId,
    String alimentoNome,
    Integer quantidadeGramas,
    Integer calorias,
    Double proteinaGramas,
    Double carboidratoGramas,
    Double gorduraGramas
) {
}
