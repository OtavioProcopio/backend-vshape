package bit3.union.vshape.diet.mapper;

import bit3.union.vshape.diet.domain.Alimento;
import bit3.union.vshape.diet.dto.AlimentoResponseDTO;
import bit3.union.vshape.diet.dto.CreateAlimentoDTO;

/**
 * Mapper para converter entre entidade Alimento e DTOs.
 */
public class AlimentoMapper {

    private AlimentoMapper() {
        // Classe utilitária
    }

    /**
     * Converte entidade Alimento para AlimentoResponseDTO.
     */
    public static AlimentoResponseDTO toResponseDTO(Alimento alimento) {
        return new AlimentoResponseDTO(
            alimento.getId(),
            alimento.getNome(),
            alimento.getKcalPor100g(),
            alimento.getProteinaPor100g(),
            alimento.getCarboidratoPor100g(),
            alimento.getGorduraPor100g(),
            alimento.getCategoria(),
            alimento.getPadrao(),
            alimento.getCriadoEm()
        );
    }

    /**
     * Converte CreateAlimentoDTO para entidade Alimento.
     */
    public static Alimento toEntity(CreateAlimentoDTO dto) {
        return Alimento.builder()
            .nome(dto.nome())
            .kcalPor100g(dto.kcalPor100g())
            .proteinaPor100g(dto.proteinaPor100g())
            .carboidratoPor100g(dto.carboidratoPor100g())
            .gorduraPor100g(dto.gorduraPor100g())
            .categoria(dto.categoria())
            .padrao(false)
            .build();
    }
}
