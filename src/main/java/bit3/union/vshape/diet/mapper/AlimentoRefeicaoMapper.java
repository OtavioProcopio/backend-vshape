package bit3.union.vshape.diet.mapper;

import bit3.union.vshape.diet.domain.AlimentoRefeicao;
import bit3.union.vshape.diet.dto.AlimentoRefeicaoDTO;

/**
 * Mapper para converter entre entidade AlimentoRefeicao e DTOs.
 */
public class AlimentoRefeicaoMapper {

    private AlimentoRefeicaoMapper() {
        // Classe utilitária
    }

    /**
     * Converte entidade AlimentoRefeicao para AlimentoRefeicaoDTO.
     */
    public static AlimentoRefeicaoDTO toDTO(AlimentoRefeicao alimentoRefeicao) {
        return new AlimentoRefeicaoDTO(
            alimentoRefeicao.getId(),
            alimentoRefeicao.getAlimento().getId(),
            alimentoRefeicao.getAlimento().getNome(),
            alimentoRefeicao.getQuantidadeGramas(),
            alimentoRefeicao.getCalorias(),
            alimentoRefeicao.getProteinaGramas(),
            alimentoRefeicao.getCarboidratoGramas(),
            alimentoRefeicao.getGorduraGramas()
        );
    }
}
