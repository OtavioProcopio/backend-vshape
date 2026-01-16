package bit3.union.vshape.workout.mapper;

import bit3.union.vshape.workout.domain.ExercicioTreino;
import bit3.union.vshape.workout.dto.ExercicioTreinoDTO;

/**
 * Mapper responsável por converter entidades de ExercicioTreino em DTOs.
 */
public class ExercicioTreinoMapper {

    private ExercicioTreinoMapper() {
        // Utility class
    }

    /**
     * Converte ExercicioTreino em ExercicioTreinoDTO.
     *
     * @param exercicioTreino entidade ExercicioTreino
     * @return ExercicioTreinoDTO
     */
    public static ExercicioTreinoDTO toDTO(ExercicioTreino exercicioTreino) {
        if (exercicioTreino == null || exercicioTreino.getExercicio() == null) {
            return null;
        }

        return new ExercicioTreinoDTO(
            exercicioTreino.getExercicio().getId(),
            exercicioTreino.getExercicio().getNome(),
            exercicioTreino.getExercicio().getMusculoAlvo(),
            exercicioTreino.getOrdem(),
            exercicioTreino.getSeries(),
            exercicioTreino.getRepeticoes(),
            exercicioTreino.getCargaKg(),
            exercicioTreino.getDescansoSegundos(),
            exercicioTreino.getObservacoes()
        );
    }
}
