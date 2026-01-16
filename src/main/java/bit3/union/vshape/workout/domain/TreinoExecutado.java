package bit3.union.vshape.workout.domain;

import bit3.union.vshape.user.domain.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidade que registra o histórico de treinos executados pelo usuário.
 * Diferente do Treino prescrito, este é o treino que o usuário realmente fez.
 */
@Entity
@Table(name = "treinos_executados")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TreinoExecutado {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Usuário que executou o treino.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @NotNull(message = "Usuário é obrigatório")
    private User user;

    /**
     * Treino prescrito (opcional - pode ser null se foi treino livre).
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "treino_prescrito_id")
    private Treino treinoPrescrito;

    /**
     * Data de execução do treino.
     */
    @Column(nullable = false)
    @NotNull(message = "Data de execução é obrigatória")
    private LocalDate dataExecucao;

    /**
     * Descrição do treino executado.
     * Exemplo: "Treino de Peito e Tríceps - 45 minutos"
     */
    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    @Column(length = 500)
    private String descricao;

    /**
     * Duração do treino em minutos.
     */
    @Min(value = 1, message = "Duração deve ser maior que 0")
    @Max(value = 300, message = "Duração deve ser menor que 300 minutos")
    @Column(nullable = false)
    private Integer duracaoMinutos;

    /**
     * Sensação após o treino (1-5).
     * 1 = Péssimo, 2 = Ruim, 3 = Normal, 4 = Bom, 5 = Excelente
     */
    @Min(value = 1, message = "Sensação deve ser entre 1 e 5")
    @Max(value = 5, message = "Sensação deve ser entre 1 e 5")
    private Integer sensacao;

    /**
     * Observações adicionais sobre o treino.
     */
    @Size(max = 1000, message = "Observações devem ter no máximo 1000 caracteres")
    @Column(length = 1000)
    private String observacoes;

    /**
     * Indica se completou o treino prescrito integralmente.
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean completouIntegral = true;

    /**
     * Data e hora de registro.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime registradoEm;

    @PrePersist
    protected void onCreate() {
        if (registradoEm == null) {
            registradoEm = LocalDateTime.now();
        }
    }
}
