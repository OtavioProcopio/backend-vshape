package bit3.union.vshape.diet.mapper;

import bit3.union.vshape.diet.domain.Dieta;
import bit3.union.vshape.diet.dto.DietaResponseDTO;
import bit3.union.vshape.diet.dto.DietaSummaryDTO;

import java.util.stream.Collectors;

/**
 * Mapper responsável por converter entidades de Dieta em DTOs.
 */
public class DietaMapper {

    private DietaMapper() {
        // Utility class
    }

    /**
     * Converte Dieta em DietaResponseDTO com todas as refeições.
     *
     * @param dieta entidade Dieta
     * @return DietaResponseDTO
     */
    public static DietaResponseDTO toResponseDTO(Dieta dieta) {
        if (dieta == null) {
            return null;
        }

        return new DietaResponseDTO(
            dieta.getId(),
            dieta.getNome(),
            dieta.getDescricao(),
            dieta.getObjetivo(),
            dieta.getCaloriasTotais(),
            dieta.getProteinaTotalGramas(),
            dieta.getCarboidratoTotalGramas(),
            dieta.getGorduraTotalGramas(),
            dieta.getPadrao(),
            dieta.getUsuario() != null ? dieta.getUsuario().getId() : null,
            dieta.getRefeicoes().stream()
                .map(RefeicaoDietaMapper::toDTO)
                .collect(Collectors.toList()),
            dieta.getCriadaEm(),
            dieta.getAtualizadaEm()
        );
    }

    /**
     * Converte Dieta em DietaSummaryDTO (resumido).
     *
     * @param dieta entidade Dieta
     * @return DietaSummaryDTO
     */
    public static DietaSummaryDTO toSummaryDTO(Dieta dieta) {
        if (dieta == null) {
            return null;
        }

        return new DietaSummaryDTO(
            dieta.getId(),
            dieta.getNome(),
            dieta.getDescricao(),
            dieta.getObjetivo(),
            dieta.getCaloriasTotais(),
            dieta.getPadrao(),
            dieta.getRefeicoes() != null ? dieta.getRefeicoes().size() : 0
        );
    }
}
