package bit3.union.vshape.user.dto;

import bit3.union.vshape.shared.enums.SexoBiologico;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public record UserDashboardDTO(
    UUID userId,
    String email,
    ProfileInfo profile,
    PreferencesInfo preferences,
    ActiveGoalInfo activeGoal,
    LatestBodyRecordInfo latestBodyRecord
) {
    public record ProfileInfo(
        String nome,
        LocalDate dataNascimento,
        SexoBiologico sexoBiologico,
        Integer alturaCm
    ) {
    }

    public record PreferencesInfo(
        Boolean notificacoesAtivas,
        LocalTime horarioTreino
    ) {
    }

    public record ActiveGoalInfo(
        UUID goalId,
        String tipo,
        String descricao
    ) {
    }

    public record LatestBodyRecordInfo(
        UUID recordId,
        String pesoKg,
        String cinturaCm,
        String quadrilCm,
        String peitoCm,
        String bracoCm,
        String pernaCm,
        String dataRegistro
    ) {
    }
}
