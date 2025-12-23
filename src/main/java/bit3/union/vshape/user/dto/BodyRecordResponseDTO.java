package bit3.union.vshape.user.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record BodyRecordResponseDTO(
    UUID id,
    BigDecimal pesoKg,
    BigDecimal cinturaCm,
    BigDecimal quadrilCm,
    BigDecimal peitoCm,
    BigDecimal bracoCm,
    BigDecimal pernaCm,
    LocalDateTime dataRegistro
) {
}
