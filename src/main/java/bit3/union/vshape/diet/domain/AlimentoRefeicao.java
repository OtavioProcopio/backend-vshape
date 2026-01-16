package bit3.union.vshape.diet.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Entidade que representa a relação entre um Alimento e uma Refeição,
 * incluindo a quantidade consumida em gramas.
 */
@Entity
@Table(name = "alimentos_refeicao")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlimentoRefeicao {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Refeição à qual o alimento pertence.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "refeicao_id", nullable = false)
    private Refeicao refeicao;

    /**
     * Alimento associado à refeição.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "alimento_id", nullable = false)
    private Alimento alimento;

    /**
     * Quantidade do alimento em gramas.
     */
    @Min(value = 1, message = "Quantidade deve ser maior ou igual a 1")
    @Column(nullable = false)
    private Integer quantidadeGramas;

    /**
     * Calorias calculadas baseadas na quantidade.
     * Calculado automaticamente: (kcalPor100g * quantidadeGramas) / 100
     */
    @Column(nullable = false)
    private Integer calorias;

    /**
     * Proteínas calculadas baseadas na quantidade (gramas).
     */
    @Column(nullable = false)
    private Double proteinaGramas;

    /**
     * Carboidratos calculados baseados na quantidade (gramas).
     */
    @Column(nullable = false)
    private Double carboidratoGramas;

    /**
     * Gorduras calculadas baseadas na quantidade (gramas).
     */
    @Column(nullable = false)
    private Double gorduraGramas;

    /**
     * Calcula os valores nutricionais baseados na quantidade.
     */
    public void calcularValoresNutricionais() {
        if (alimento != null && quantidadeGramas != null) {
            double fator = quantidadeGramas / 100.0;
            this.calorias = (int) (alimento.getKcalPor100g() * fator);
            this.proteinaGramas = alimento.getProteinaPor100g() * fator;
            this.carboidratoGramas = alimento.getCarboidratoPor100g() * fator;
            this.gorduraGramas = alimento.getGorduraPor100g() * fator;
        }
    }
}
