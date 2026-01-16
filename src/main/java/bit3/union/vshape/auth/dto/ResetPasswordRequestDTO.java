package bit3.union.vshape.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para finalizar o fluxo de recuperação de senha.
 */
public record ResetPasswordRequestDTO(
    @NotBlank
    String token,

    @NotBlank
    @Size(min = 8, max = 64)
    String newPassword
) {
}
