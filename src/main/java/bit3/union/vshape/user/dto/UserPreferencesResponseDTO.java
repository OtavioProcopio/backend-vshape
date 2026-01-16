package bit3.union.vshape.user.dto;

import java.time.LocalTime;

public record UserPreferencesResponseDTO(
    Boolean notificacoesAtivas,
    LocalTime horarioTreino
) {
}
