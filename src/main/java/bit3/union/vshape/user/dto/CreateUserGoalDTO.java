package bit3.union.vshape.user.dto;

import bit3.union.vshape.shared.enums.UserGoalType;

public record CreateUserGoalDTO(
    UserGoalType tipo,
    String descricao
) {
}
