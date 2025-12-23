package bit3.union.vshape.user.mapper;

import bit3.union.vshape.user.domain.User;
import bit3.union.vshape.user.domain.UserProfile;
import bit3.union.vshape.user.dto.UserResponseDTO;

/**
 * Mapper responsável por converter entidades de User em DTOs e vice-versa.
 */
public class UserMapper {

    private UserMapper() {
        // Utility class
    }

    /**
     * Converte User e UserProfile em UserResponseDTO.
     *
     * @param user entidade User
     * @param profile entidade UserProfile
     * @return UserResponseDTO
     */
    public static UserResponseDTO toResponseDTO(User user, UserProfile profile) {
        return new UserResponseDTO(
            user.getId(),
            user.getEmail(),
            user.getActive(),
            user.getCreatedAt(),
            new UserResponseDTO.UserProfileDTO(
                profile.getNome(),
                profile.getDataNascimento(),
                profile.getSexoBiologico(),
                profile.getAlturaCm()
            )
        );
    }
}
