package bit3.union.vshape.user.mapper;

import bit3.union.vshape.user.domain.UserBodyRecord;
import bit3.union.vshape.user.dto.BodyRecordResponseDTO;

/**
 * Mapper responsável por converter entidades de UserBodyRecord em DTOs.
 */
public class BodyRecordMapper {

    private BodyRecordMapper() {
        // Utility class
    }

    /**
     * Converte UserBodyRecord em BodyRecordResponseDTO.
     *
     * @param record entidade UserBodyRecord
     * @return BodyRecordResponseDTO
     */
    public static BodyRecordResponseDTO toResponseDTO(UserBodyRecord record) {
        return new BodyRecordResponseDTO(
            record.getId(),
            record.getPesoKg(),
            record.getCinturaCm(),
            record.getQuadrilCm(),
            record.getPeitoCm(),
            record.getBracoCm(),
            record.getPernaCm(),
            record.getDataRegistro()
        );
    }
}
