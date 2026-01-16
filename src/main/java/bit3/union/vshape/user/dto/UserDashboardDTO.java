package bit3.union.vshape.user.dto;

import java.util.UUID;

/**
 * DTO agregado com todas as informações do dashboard do usuário.
 */
public record UserDashboardDTO(
    UUID userId,
    String email,
    UserResponseDTO.UserProfileDTO perfil,
    UserPreferencesResponseDTO preferences,
    UserGoalResponseDTO activeGoal,
    BodyRecordResponseDTO latestBodyRecord
) {
}
