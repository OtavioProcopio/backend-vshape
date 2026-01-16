package bit3.union.vshape.diet.domain;

import bit3.union.vshape.user.domain.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidade que representa a relação entre um Usuário e uma Dieta.
 * Armazena quando o usuário adicionou a dieta à sua rotina.
 */
@Entity
@Table(name = "usuarios_dietas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDieta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Usuário que possui a dieta.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private User usuario;

    /**
     * Dieta associada ao usuário.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dieta_id", nullable = false)
    private Dieta dieta;

    /**
     * Data e hora em que a dieta foi adicionada à rotina do usuário.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime adicionadaEm;

    /**
     * Indica se a dieta está ativa na rotina atual do usuário.
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean ativa = true;

    @PrePersist
    protected void onCreate() {
        if (adicionadaEm == null) {
            adicionadaEm = LocalDateTime.now();
        }
    }
}
