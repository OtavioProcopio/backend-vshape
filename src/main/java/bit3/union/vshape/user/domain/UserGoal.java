package bit3.union.vshape.user.domain;

import bit3.union.vshape.shared.enums.UserGoalType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidade que representa um objetivo do usuário.
 * Apenas um objetivo pode estar ativo por vez.
 */
@Entity
@Table(name = "user_goals")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User usuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserGoalType tipo;

    @Column(length = 500)
    private String descricao;

    @Column(nullable = false)
    private Boolean ativo = false;

    @Column(nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @PrePersist
    protected void onCreate() {
        criadoEm = LocalDateTime.now();
    }

    /**
     * Construtor para criação de novo objetivo.
     */
    public UserGoal(User usuario, UserGoalType tipo, String descricao) {
        this.usuario = usuario;
        this.tipo = tipo;
        this.descricao = descricao;
        this.ativo = false;
    }
}
