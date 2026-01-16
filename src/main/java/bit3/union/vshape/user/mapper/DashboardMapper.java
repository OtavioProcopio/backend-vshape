package bit3.union.vshape.user.mapper;

import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.domain.UserBodyRecord;
import bit3.union.vshape.user.domain.UserGoal;
import bit3.union.vshape.user.domain.UserPreferences;
import bit3.union.vshape.user.domain.UserProfile;
import bit3.union.vshape.user.dto.BodyRecordResponseDTO;
import bit3.union.vshape.user.dto.UserDashboardDTO;
import bit3.union.vshape.user.dto.UserGoalResponseDTO;
import bit3.union.vshape.user.dto.UserPreferencesResponseDTO;
import bit3.union.vshape.user.dto.UserResponseDTO;

public class DashboardMapper {

    private DashboardMapper() {
        // Utility class
    }

    public static UserDashboardDTO toDTO(
            User user,
            UserProfile profile,
            UserPreferences preferences,
            UserGoal activeGoal,
            UserBodyRecord latestBodyRecord) {

        UserResponseDTO.UserProfileDTO profileDTO = new UserResponseDTO.UserProfileDTO(
                profile.getNome(),
                profile.getDataNascimento(),
                profile.getSexoBiologico(),
                profile.getAlturaCm()
        );

        UserPreferencesResponseDTO preferencesDTO = new UserPreferencesResponseDTO(
                preferences.getNotificacoesAtivas(),
                preferences.getHorarioTreino()
        );

        UserGoalResponseDTO activeGoalDTO = activeGoal != null ? UserGoalMapper.toResponseDTO(activeGoal) : null;
        BodyRecordResponseDTO latestBodyRecordDTO = latestBodyRecord != null ? BodyRecordMapper.toResponseDTO(latestBodyRecord) : null;

        return new UserDashboardDTO(
                user.getId(),
                user.getEmail(),
                profileDTO,
                preferencesDTO,
                activeGoalDTO,
                latestBodyRecordDTO
        );
    }
}
