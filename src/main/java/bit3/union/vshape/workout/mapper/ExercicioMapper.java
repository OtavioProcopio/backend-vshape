package bit3.union.vshape.workout.mapper;

import bit3.union.vshape.workout.domain.Exercicio;
import bit3.union.vshape.workout.dto.CreateExercicioDTO;
import bit3.union.vshape.workout.dto.ExercicioResponseDTO;

/**
 * Mapper responsável por converter entidades de Exercicio em DTOs e vice-versa.
 */
public class ExercicioMapper {

    private ExercicioMapper() {
        // Utility class
    }

    /**
     * Converte Exercicio em ExercicioResponseDTO.
     *
     * @param exercicio entidade Exercicio
     * @return ExercicioResponseDTO
     */
    public static ExercicioResponseDTO toResponseDTO(Exercicio exercicio) {
        if (exercicio == null) {
            return null;
        }

        return new ExercicioResponseDTO(
            exercicio.getId(),
            exercicio.getNome(),
            exercicio.getMusculoAlvo(),
            exercicio.getMusculoSecundario(),
            exercicio.getEquipamento(),
            exercicio.getObservacoes(),
            exercicio.getPadrao()
        );
    }

    /**
     * Converte CreateExercicioDTO em Exercicio.
     *
     * @param dto DTO de criação
     * @return entidade Exercicio
     */
    public static Exercicio toEntity(CreateExercicioDTO dto) {
        if (dto == null) {
            return null;
        }

        return Exercicio.builder()
            .nome(dto.nome())
            .musculoAlvo(dto.musculoAlvo())
            .musculoSecundario(dto.musculoSecundario())
            .equipamento(dto.equipamento())
            .observacoes(dto.observacoes())
            .padrao(false)
            .build();
    }
}
