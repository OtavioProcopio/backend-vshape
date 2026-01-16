package bit3.union.vshape.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO para iniciar o fluxo de recuperação de senha.
 */
public record ForgotPasswordRequestDTO(
    @Email
    @NotBlank
    String email
) {
}
