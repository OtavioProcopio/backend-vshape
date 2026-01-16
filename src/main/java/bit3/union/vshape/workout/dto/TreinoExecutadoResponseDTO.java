package bit3.union.vshape.workout.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO de resposta com dados de um treino executado.
 */
public record TreinoExecutadoResponseDTO(
    UUID id,
    UUID userId,
    UUID treinoPrescritoId,
    String treinoPrescritoNome,
    LocalDate dataExecucao,
    String descricao,
    Integer duracaoMinutos,
    Integer sensacao,
    String observacoes,
    Boolean completouIntegral,
    LocalDateTime registradoEm
) {
}
