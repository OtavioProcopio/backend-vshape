package bit3.union.vshape.diet.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Entidade que representa uma refeição dentro de uma dieta.
 * Contém lista de alimentos com suas quantidades.
 * Os valores nutricionais são calculados automaticamente a partir dos alimentos.
 */
@Entity
@Table(name = "refeicoes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Refeicao {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Nome da refeição.
     * Exemplo: "Café da Manhã", "Almoço", "Lanche da Tarde", "Jantar", "Ceia"
     */
    @NotBlank(message = "Nome da refeição é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    /**
     * Descrição detalhada da refeição (opcional).
     */
    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    @Column(length = 500)
    private String descricao;

    /**
     * Horário sugerido para a refeição.
     * Exemplo: "07:00", "12:00", "15:00", "19:00", "22:00"
     */
    @Size(max = 10, message = "Horário deve ter no máximo 10 caracteres")
    @Column(length = 10)
    private String horarioSugerido;

    /**
     * Observações adicionais sobre a refeição (opcional).
     */
    @Size(max = 500, message = "Observações devem ter no máximo 500 caracteres")
    @Column(length = 500)
    private String observacoes;

    /**
     * Indica se a refeição é padrão do sistema.
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean padrao = false;

    /**
     * Lista de alimentos da refeição com suas quantidades.
     */
    @OneToMany(mappedBy = "refeicao", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<AlimentoRefeicao> alimentos = new ArrayList<>();

    /**
     * Data e hora de criação da refeição.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime criadaEm;

    @PrePersist
    protected void onCreate() {
        if (criadaEm == null) {
            criadaEm = LocalDateTime.now();
        }
    }

    /**
     * Adiciona um alimento à refeição.
     */
    public void adicionarAlimento(AlimentoRefeicao alimentoRefeicao) {
        alimentos.add(alimentoRefeicao);
        alimentoRefeicao.setRefeicao(this);
    }

    /**
     * Remove um alimento da refeição.
     */
    public void removerAlimento(AlimentoRefeicao alimentoRefeicao) {
        alimentos.remove(alimentoRefeicao);
        alimentoRefeicao.setRefeicao(null);
    }

    /**
     * Calcula o total de calorias da refeição.
     */
    public int calcularCaloriasTotais() {
        return alimentos.stream()
            .mapToInt(AlimentoRefeicao::getCalorias)
            .sum();
    }

    /**
     * Calcula o total de proteínas da refeição.
     */
    public double calcularProteinaTotalGramas() {
        return alimentos.stream()
            .mapToDouble(AlimentoRefeicao::getProteinaGramas)
            .sum();
    }

    /**
     * Calcula o total de carboidratos da refeição.
     */
    public double calcularCarboidratoTotalGramas() {
        return alimentos.stream()
            .mapToDouble(AlimentoRefeicao::getCarboidratoGramas)
            .sum();
    }

    /**
     * Calcula o total de gorduras da refeição.
     */
    public double calcularGorduraTotalGramas() {
        return alimentos.stream()
            .mapToDouble(AlimentoRefeicao::getGorduraGramas)
            .sum();
    }
}
