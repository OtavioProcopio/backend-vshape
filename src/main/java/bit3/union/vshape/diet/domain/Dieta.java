package bit3.union.vshape.diet.domain;

import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.user.domain.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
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
 * Entidade que representa um plano alimentar/dieta.
 * Uma dieta pode ser padrão do sistema ou personalizada por um usuário.
 */
@Entity
@Table(name = "dietas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Dieta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Nome da dieta.
     * Exemplo: "Dieta Hipertrofia 3000 kcal", "Dieta Emagrecimento Low Carb"
     */
    @NotBlank(message = "Nome da dieta é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    /**
     * Descrição detalhada da dieta.
     */
    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    @Column(length = 500)
    private String descricao;

    /**
     * Objetivo da dieta.
     * Usado para classificar e sugerir dietas adequadas ao objetivo do usuário.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private UserGoalType objetivo;

    /**
     * Total de calorias diárias da dieta (kcal).
     */
    @Min(value = 0, message = "Calorias devem ser maior ou igual a 0")
    @Column(nullable = false)
    private Integer caloriasTotais;

    /**
     * Total de proteínas diárias em gramas.
     */
    @Min(value = 0, message = "Proteínas devem ser maior ou igual a 0")
    @Column(nullable = false)
    private Double proteinaTotalGramas;

    /**
     * Total de carboidratos diários em gramas.
     */
    @Min(value = 0, message = "Carboidratos devem ser maior ou igual a 0")
    @Column(nullable = false)
    private Double carboidratoTotalGramas;

    /**
     * Total de gorduras diárias em gramas.
     */
    @Min(value = 0, message = "Gorduras devem ser maior ou igual a 0")
    @Column(nullable = false)
    private Double gorduraTotalGramas;

    /**
     * Indica se a dieta é padrão do sistema ou personalizada.
     * Dietas padrão não podem ser editadas ou deletadas por usuários.
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean padrao = false;

    /**
     * Usuário criador da dieta (apenas para dietas personalizadas).
     * Null para dietas padrão do sistema.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private User usuario;

    /**
     * Lista de refeições da dieta com suas ordens.
     */
    @OneToMany(mappedBy = "dieta", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("ordem ASC")
    @org.hibernate.annotations.BatchSize(size = 10)
    @Builder.Default
    private List<RefeicaoDieta> refeicoes = new ArrayList<>();

    /**
     * Data e hora de criação da dieta.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime criadaEm;

    /**
     * Data e hora da última atualização da dieta.
     */
    @Column
    private LocalDateTime atualizadaEm;

    @PrePersist
    protected void onCreate() {
        if (criadaEm == null) {
            criadaEm = LocalDateTime.now();
        }
        atualizadaEm = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        atualizadaEm = LocalDateTime.now();
    }

    /**
     * Adiciona uma refeição à dieta.
     * 
     * @param refeicaoDieta refeição a ser adicionada
     */
    public void adicionarRefeicao(RefeicaoDieta refeicaoDieta) {
        refeicoes.add(refeicaoDieta);
        refeicaoDieta.setDieta(this);
    }

    /**
     * Remove uma refeição da dieta.
     * 
     * @param refeicaoDieta refeição a ser removida
     */
    public void removerRefeicao(RefeicaoDieta refeicaoDieta) {
        refeicoes.remove(refeicaoDieta);
        refeicaoDieta.setDieta(null);
    }
}
