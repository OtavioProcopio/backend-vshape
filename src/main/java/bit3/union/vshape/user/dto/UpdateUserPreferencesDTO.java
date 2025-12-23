package bit3.union.vshape.user.dto;

import java.time.LocalTime;

public record UpdateUserPreferencesDTO(
    Boolean notificacoesAtivas,
    LocalTime horarioTreino
) {
}
