package bit3.union.vshape.workout.domain;

import bit3.union.vshape.user.domain.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidade que representa a relação entre um Usuário e um Treino.
 * Armazena quando o usuário adicionou o treino à sua rotina.
 */
@Entity
@Table(name = "usuarios_treinos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioTreino {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Usuário que possui o treino.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private User usuario;

    /**
     * Treino associado ao usuário.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "treino_id", nullable = false)
    private Treino treino;

    /**
     * Data e hora em que o treino foi adicionado à rotina do usuário.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime adicionadoEm;

    /**
     * Indica se o treino está ativo na rotina atual do usuário.
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean ativo = true;

    @PrePersist
    protected void onCreate() {
        if (adicionadoEm == null) {
            adicionadoEm = LocalDateTime.now();
        }
    }
}
