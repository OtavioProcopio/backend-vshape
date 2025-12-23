package bit3.union.vshape.user.dto;

import bit3.union.vshape.shared.enums.SexoBiologico;

import java.time.LocalDate;

public record CreateUserDTO(
    String email,
    String password,
    String nome,
    LocalDate dataNascimento,
    SexoBiologico sexoBiologico,
    Integer alturaCm
) {
}
