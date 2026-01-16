package bit3.union.vshape.workout.domain;

import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.user.domain.User;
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
 * Entidade que representa um treino de exercícios.
 * Um treino pode ser padrão do sistema ou personalizado por um usuário.
 */
@Entity
@Table(name = "treinos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Treino {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Nome do treino.
     * Exemplo: "Treino A - Peito e Tríceps", "Full Body Iniciante"
     */
    @NotBlank(message = "Nome do treino é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    /**
     * Descrição detalhada do treino.
     */
    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    @Column(length = 500)
    private String descricao;

    /**
     * Objetivo do treino.
     * Usado para classificar e sugerir treinos adequados ao objetivo do usuário.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private UserGoalType objetivo;

    /**
     * Indica se o treino é padrão do sistema ou personalizado.
     * Treinos padrão não podem ser editados ou deletados por usuários.
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean padrao = false;

    /**
     * Usuário criador do treino (apenas para treinos personalizados).
     * Null para treinos padrão do sistema.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private User usuario;

    /**
     * Lista de exercícios do treino com suas configurações.
     */
    @OneToMany(mappedBy = "treino", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("ordem ASC")
    @org.hibernate.annotations.BatchSize(size = 10)
    @Builder.Default
    private List<ExercicioTreino> exercicios = new ArrayList<>();

    /**
     * Data e hora de criação do treino.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    /**
     * Data e hora da última atualização do treino.
     */
    @Column
    private LocalDateTime atualizadoEm;

    @PrePersist
    protected void onCreate() {
        if (criadoEm == null) {
            criadoEm = LocalDateTime.now();
        }
        atualizadoEm = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        atualizadoEm = LocalDateTime.now();
    }

    /**
     * Adiciona um exercício ao treino.
     * 
     * @param exercicioTreino exercício a ser adicionado
     */
    public void adicionarExercicio(ExercicioTreino exercicioTreino) {
        exercicios.add(exercicioTreino);
        exercicioTreino.setTreino(this);
    }

    /**
     * Remove um exercício do treino.
     * 
     * @param exercicioTreino exercício a ser removido
     */
    public void removerExercicio(ExercicioTreino exercicioTreino) {
        exercicios.remove(exercicioTreino);
        exercicioTreino.setTreino(null);
    }
}
