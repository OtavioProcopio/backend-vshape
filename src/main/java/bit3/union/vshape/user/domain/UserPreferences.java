package bit3.union.vshape.user.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.UUID;

/**
 * Entidade que representa as preferências do usuário.
 * Armazena configurações de notificações e horários.
 */
@Entity
@Table(name = "user_preferences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserPreferences {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User usuario;

    @Column(nullable = false)
    private Boolean notificacoesAtivas = false;

    @Column
    private LocalTime horarioTreino;

    /**
     * Construtor para criação de novas preferências.
     */
    public UserPreferences(User usuario) {
        this.usuario = usuario;
        this.notificacoesAtivas = false;
    }
}
