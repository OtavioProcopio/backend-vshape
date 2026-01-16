package bit3.union.vshape.workout.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Entidade que representa a relação entre um Treino e um Exercício,
 * incluindo informações de séries, repetições e carga.
 */
@Entity
@Table(name = "exercicios_treino",
    uniqueConstraints = @UniqueConstraint(columnNames = {"treino_id", "ordem"}))
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExercicioTreino {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Treino ao qual o exercício pertence.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "treino_id", nullable = false)
    private Treino treino;

    /**
     * Exercício associado ao treino.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exercicio_id", nullable = false)
    private Exercicio exercicio;

    /**
     * Ordem do exercício dentro do treino.
     * Usado para manter a sequência de execução.
     */
    @Min(value = 1, message = "Ordem deve ser maior ou igual a 1")
    @Column(nullable = false)
    private Integer ordem;

    /**
     * Número de séries do exercício.
     */
    @Min(value = 1, message = "Número de séries deve ser maior ou igual a 1")
    @Column(nullable = false)
    private Integer series;

    /**
     * Número de repetições por série.
     */
    @Min(value = 1, message = "Número de repetições deve ser maior ou igual a 1")
    @Column(nullable = false)
    private Integer repeticoes;

    /**
     * Carga utilizada no exercício (em kg).
     * Pode ser null para exercícios com peso corporal.
     */
    @Min(value = 0, message = "Carga deve ser maior ou igual a 0")
    @Column
    private Double cargaKg;

    /**
     * Tempo de descanso entre séries (em segundos).
     */
    @Min(value = 0, message = "Descanso deve ser maior ou igual a 0")
    @Column
    private Integer descansoSegundos;

    /**
     * Observações específicas para este exercício no treino.
     */
    @Column(length = 500)
    private String observacoes;
}
