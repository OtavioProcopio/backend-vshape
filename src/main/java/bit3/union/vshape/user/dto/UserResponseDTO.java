package bit3.union.vshape.user.dto;

import bit3.union.vshape.shared.enums.SexoBiologico;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponseDTO(
    UUID id,
    String email,
    Boolean active,
    LocalDateTime createdAt,
    UserProfileDTO profile
) {
    public record UserProfileDTO(
        String nome,
        LocalDate dataNascimento,
        SexoBiologico sexoBiologico,
        Integer alturaCm
    ) {
    }
}
