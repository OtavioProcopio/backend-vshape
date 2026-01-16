package bit3.union.vshape.diet.mapper;

import bit3.union.vshape.diet.domain.Refeicao;
import bit3.union.vshape.diet.dto.CreateRefeicaoDTO;
import bit3.union.vshape.diet.dto.RefeicaoResponseDTO;

import java.util.stream.Collectors;

/**
 * Mapper responsável por converter entidades de Refeicao em DTOs e vice-versa.
 */
public class RefeicaoMapper {

    private RefeicaoMapper() {
        // Utility class
    }

    /**
     * Converte Refeicao em RefeicaoResponseDTO.
     *
     * @param refeicao entidade Refeicao
     * @return RefeicaoResponseDTO
     */
    public static RefeicaoResponseDTO toResponseDTO(Refeicao refeicao) {
        if (refeicao == null) {
            return null;
        }

        return new RefeicaoResponseDTO(
            refeicao.getId(),
            refeicao.getNome(),
            refeicao.getDescricao(),
            refeicao.getHorarioSugerido(),
            refeicao.getObservacoes(),
            refeicao.getPadrao(),
            refeicao.getAlimentos().stream()
                .map(AlimentoRefeicaoMapper::toDTO)
                .collect(Collectors.toList()),
            refeicao.calcularCaloriasTotais(),
            refeicao.calcularProteinaTotalGramas(),
            refeicao.calcularCarboidratoTotalGramas(),
            refeicao.calcularGorduraTotalGramas(),
            refeicao.getCriadaEm()
        );
    }

    /**
     * Converte CreateRefeicaoDTO em Refeicao.
     *
     * @param dto DTO de criação
     * @return entidade Refeicao
     */
    public static Refeicao toEntity(CreateRefeicaoDTO dto) {
        if (dto == null) {
            return null;
        }

        return Refeicao.builder()
            .nome(dto.nome())
            .descricao(dto.descricao())
            .horarioSugerido(dto.horarioSugerido())
            .observacoes(dto.observacoes())
            .padrao(false)
            .build();
    }
}
