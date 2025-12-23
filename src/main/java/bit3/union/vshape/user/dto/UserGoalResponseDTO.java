package bit3.union.vshape.user.dto;

import bit3.union.vshape.shared.enums.UserGoalType;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserGoalResponseDTO(
    UUID id,
    UserGoalType tipo,
    String descricao,
    Boolean ativo,
    LocalDateTime createdAt
) {
}
