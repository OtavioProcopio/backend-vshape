package bit3.union.vshape.diet.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Entidade que representa a relação entre uma Dieta e uma Refeição,
 * incluindo a ordem de execução ao longo do dia.
 */
@Entity
@Table(name = "refeicoes_dieta",
    uniqueConstraints = @UniqueConstraint(columnNames = {"dieta_id", "ordem"}))
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RefeicaoDieta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Dieta à qual a refeição pertence.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dieta_id", nullable = false)
    private Dieta dieta;

    /**
     * Refeição associada à dieta.
     */
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "refeicao_id", nullable = false)
    private Refeicao refeicao;

    /**
     * Ordem da refeição dentro da dieta.
     * Usado para manter a sequência ao longo do dia (1 = primeira refeição, etc).
     */
    @Column(nullable = false)
    private Integer ordem;
}
