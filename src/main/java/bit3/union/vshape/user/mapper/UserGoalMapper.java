package bit3.union.vshape.user.mapper;

import bit3.union.vshape.user.domain.UserGoal;
import bit3.union.vshape.user.dto.UserGoalResponseDTO;

/**
 * Mapper responsável por converter entidades de UserGoal em DTOs.
 */
public class UserGoalMapper {

    private UserGoalMapper() {
        // Utility class
    }

    /**
     * Converte UserGoal em UserGoalResponseDTO.
     *
     * @param goal entidade UserGoal
     * @return UserGoalResponseDTO
     */
    public static UserGoalResponseDTO toResponseDTO(UserGoal goal) {
        return new UserGoalResponseDTO(
            goal.getId(),
            goal.getTipo(),
            goal.getDescricao(),
            goal.getAtivo(),
            goal.getCreatedAt()
        );
    }
}
