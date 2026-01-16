package bit3.union.vshape.diet.dto;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO de resposta com os dados de um alimento.
 */
public record AlimentoResponseDTO(
    UUID id,
    String nome,
    Integer kcalPor100g,
    Double proteinaPor100g,
    Double carboidratoPor100g,
    Double gorduraPor100g,
    String categoria,
    Boolean padrao,
    LocalDateTime criadoEm
) {
}
