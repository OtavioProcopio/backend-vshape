package bit3.union.vshape.user.domain;

import bit3.union.vshape.shared.enums.SexoBiologico;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "user_profiles")
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private LocalDate dataNascimento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SexoBiologico sexoBiologico;

    @Column(nullable = false)
    private Integer alturaCm;

    public UserProfile() {
    }

    public UserProfile(User user, String nome, LocalDate dataNascimento, SexoBiologico sexoBiologico, Integer alturaCm) {
        this.user = user;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.sexoBiologico = sexoBiologico;
        this.alturaCm = alturaCm;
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

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public SexoBiologico getSexoBiologico() {
        return sexoBiologico;
    }

    public void setSexoBiologico(SexoBiologico sexoBiologico) {
        this.sexoBiologico = sexoBiologico;
    }

    public Integer getAlturaCm() {
        return alturaCm;
    }

    public void setAlturaCm(Integer alturaCm) {
        this.alturaCm = alturaCm;
    }
}
