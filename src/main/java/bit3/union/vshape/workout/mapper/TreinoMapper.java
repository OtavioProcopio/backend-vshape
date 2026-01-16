package bit3.union.vshape.workout.mapper;

import bit3.union.vshape.workout.domain.Treino;
import bit3.union.vshape.workout.dto.TreinoResponseDTO;
import bit3.union.vshape.workout.dto.TreinoSummaryDTO;

import java.util.stream.Collectors;

/**
 * Mapper responsável por converter entidades de Treino em DTOs.
 */
public class TreinoMapper {

    private TreinoMapper() {
        // Utility class
    }

    /**
     * Converte Treino em TreinoResponseDTO com todos os exercícios.
     *
     * @param treino entidade Treino
     * @return TreinoResponseDTO
     */
    public static TreinoResponseDTO toResponseDTO(Treino treino) {
        if (treino == null) {
            return null;
        }

        return new TreinoResponseDTO(
            treino.getId(),
            treino.getNome(),
            treino.getDescricao(),
            treino.getObjetivo(),
            treino.getPadrao(),
            treino.getUsuario() != null ? treino.getUsuario().getId() : null,
            treino.getExercicios().stream()
                .map(ExercicioTreinoMapper::toDTO)
                .collect(Collectors.toList()),
            treino.getCriadoEm(),
            treino.getAtualizadoEm()
        );
    }

    /**
     * Converte Treino em TreinoSummaryDTO (resumido).
     *
     * @param treino entidade Treino
     * @return TreinoSummaryDTO
     */
    public static TreinoSummaryDTO toSummaryDTO(Treino treino) {
        if (treino == null) {
            return null;
        }

        return new TreinoSummaryDTO(
            treino.getId(),
            treino.getNome(),
            treino.getDescricao(),
            treino.getObjetivo(),
            treino.getPadrao(),
            treino.getExercicios() != null ? treino.getExercicios().size() : 0
        );
    }
}
