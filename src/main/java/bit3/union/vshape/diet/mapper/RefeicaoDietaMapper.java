package bit3.union.vshape.diet.mapper;

import bit3.union.vshape.diet.domain.RefeicaoDieta;
import bit3.union.vshape.diet.dto.RefeicaoDietaDTO;

/**
 * Mapper responsável por converter entidades de RefeicaoDieta em DTOs.
 */
public class RefeicaoDietaMapper {

    private RefeicaoDietaMapper() {
        // Utility class
    }

    /**
     * Converte RefeicaoDieta em RefeicaoDietaDTO.
     *
     * @param refeicaoDieta entidade RefeicaoDieta
     * @return RefeicaoDietaDTO
     */
    public static RefeicaoDietaDTO toDTO(RefeicaoDieta refeicaoDieta) {
        if (refeicaoDieta == null || refeicaoDieta.getRefeicao() == null) {
            return null;
        }

        return new RefeicaoDietaDTO(
            refeicaoDieta.getOrdem(),
            RefeicaoMapper.toResponseDTO(refeicaoDieta.getRefeicao())
        );
    }
}
