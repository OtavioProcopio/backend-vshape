package bit3.union.vshape.user.domain;

import jakarta.persistence.*;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "user_preferences")
public class UserPreferences {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    private Boolean notificacoesAtivas = false;

    @Column
    private LocalTime horarioTreino;

    public UserPreferences() {
    }

    public UserPreferences(User user) {
        this.user = user;
        this.notificacoesAtivas = false;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Boolean getNotificacoesAtivas() {
        return notificacoesAtivas;
    }

    public void setNotificacoesAtivas(Boolean notificacoesAtivas) {
        this.notificacoesAtivas = notificacoesAtivas;
    }

    public LocalTime getHorarioTreino() {
        return horarioTreino;
    }

    public void setHorarioTreino(LocalTime horarioTreino) {
        this.horarioTreino = horarioTreino;
    }
}
