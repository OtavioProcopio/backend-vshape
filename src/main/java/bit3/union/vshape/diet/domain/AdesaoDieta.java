package bit3.union.vshape.diet.domain;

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
 * Entidade que registra diariamente a adesão do usuário à dieta.
 * Um scheduler perguntará diariamente se o usuário seguiu a dieta.
 */
@Entity
@Table(name = "adesoes_dieta")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdesaoDieta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Usuário que registrou a adesão.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @NotNull(message = "Usuário é obrigatório")
    private User user;

    /**
     * Dieta ativa no momento do registro.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dieta_id")
    private Dieta dieta;

    /**
     * Data da adesão.
     */
    @Column(nullable = false)
    @NotNull(message = "Data da adesão é obrigatória")
    private LocalDate dataAdesao;

    /**
     * Indica se seguiu a dieta no dia.
     */
    @Column(nullable = false)
    @NotNull(message = "Campo 'seguiuDieta' é obrigatório")
    private Boolean seguiuDieta;

    /**
     * Percentual de adesão (0-100%).
     * Exemplo: 100 = seguiu perfeitamente, 50 = seguiu metade
     */
    @Min(value = 0, message = "Percentual deve ser entre 0 e 100")
    @Max(value = 100, message = "Percentual deve ser entre 0 e 100")
    private Integer percentualAdesao;

    /**
     * Número de refeições feitas conforme o planejado.
     */
    @Min(value = 0, message = "Refeições feitas não pode ser negativo")
    private Integer refeicoesFeitasConforme;

    /**
     * Total de refeições planejadas para o dia.
     */
    @Min(value = 0, message = "Total de refeições planejadas não pode ser negativo")
    private Integer totalRefeicoesPlanejadas;

    /**
     * Observações sobre a adesão do dia.
     */
    @Size(max = 1000, message = "Observações devem ter no máximo 1000 caracteres")
    @Column(length = 1000)
    private String observacoes;

    /**
     * Sensação ao final do dia (1-5).
     * 1 = Péssimo, 2 = Ruim, 3 = Normal, 4 = Bom, 5 = Excelente
     */
    @Min(value = 1, message = "Sensação deve ser entre 1 e 5")
    @Max(value = 5, message = "Sensação deve ser entre 1 e 5")
    private Integer sensacao;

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
        if (totalRefeicoesPlanejadas != null && refeicoesFeitasConforme != null) {
            this.percentualAdesao = (int) ((refeicoesFeitasConforme * 100.0) / totalRefeicoesPlanejadas);
        }
    }
}
