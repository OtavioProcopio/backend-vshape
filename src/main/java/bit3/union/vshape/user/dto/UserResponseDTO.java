package bit3.union.vshape.user.dto;

import bit3.union.vshape.shared.enums.SexoBiologico;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO de resposta com dados completos do usuário.
 */
public record UserResponseDTO(
    UUID id,
    String email,
    Boolean ativo,
    LocalDateTime criadoEm,
    UserProfileDTO perfil
) {
    /**
     * DTO com dados do perfil do usuário.
     */
    public record UserProfileDTO(
        String nome,
        LocalDate dataNascimento,
        SexoBiologico sexoBiologico,
        Integer alturaCm
    ) {
    }
}
