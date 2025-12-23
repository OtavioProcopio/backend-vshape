package bit3.union.vshape.user.dto;

import java.math.BigDecimal;

public record CreateBodyRecordDTO(
    BigDecimal pesoKg,
    BigDecimal cinturaCm,
    BigDecimal quadrilCm,
    BigDecimal peitoCm,
    BigDecimal bracoCm,
    BigDecimal pernaCm
) {
}
