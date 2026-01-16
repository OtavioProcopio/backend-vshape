package bit3.union.vshape.workout.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidade que representa um exercício físico no sistema.
 * Armazena informações sobre o exercício, músculos trabalhados e equipamentos necessários.
 */
@Entity
@Table(name = "exercicios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Exercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Nome do exercício.
     * Exemplo: "Supino Reto", "Agachamento Livre", "Rosca Direta"
     */
    @NotBlank(message = "Nome do exercício é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    /**
     * Músculo principal trabalhado no exercício.
     * Exemplo: "Peitoral", "Quadríceps", "Bíceps"
     */
    @NotBlank(message = "Músculo alvo é obrigatório")
    @Size(max = 50, message = "Músculo alvo deve ter no máximo 50 caracteres")
    @Column(nullable = false, length = 50)
    private String musculoAlvo;

    /**
     * Músculo secundário trabalhado no exercício (opcional).
     * Exemplo: "Tríceps", "Glúteos", "Antebraço"
     */
    @Size(max = 50, message = "Músculo secundário deve ter no máximo 50 caracteres")
    @Column(length = 50)
    private String musculoSecundario;

    /**
     * Equipamento necessário para executar o exercício.
     * Exemplo: "Barra", "Halteres", "Peso Corporal", "Máquina"
     */
    @NotBlank(message = "Equipamento é obrigatório")
    @Size(max = 50, message = "Equipamento deve ter no máximo 50 caracteres")
    @Column(nullable = false, length = 50)
    private String equipamento;

    /**
     * Observações adicionais sobre a execução do exercício (opcional).
     * Exemplo: "Manter costas retas", "Descer até 90 graus"
     */
    @Size(max = 500, message = "Observações devem ter no máximo 500 caracteres")
    @Column(length = 500)
    private String observacoes;

    /**
     * Indica se o exercício é padrão do sistema ou foi criado por usuário.
     * Exercícios padrão não podem ser deletados.
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean padrao = false;

    /**
     * Data e hora de criação do exercício.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @PrePersist
    protected void onCreate() {
        if (criadoEm == null) {
            criadoEm = LocalDateTime.now();
        }
    }
}
