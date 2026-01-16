package bit3.union.vshape.user.domain;

import bit3.union.vshape.shared.enums.SexoBiologico;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Entidade que representa o perfil pessoal do usuário.
 * Contém informações demográficas e físicas.
 */
@Entity
@Table(name = "user_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User usuario;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private LocalDate dataNascimento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SexoBiologico sexoBiologico;

    @Column(nullable = false)
    private Integer alturaCm;

    /**
     * Construtor para criação de novo perfil.
     */
    public UserProfile(User usuario, String nome, LocalDate dataNascimento, SexoBiologico sexoBiologico, Integer alturaCm) {
        this.usuario = usuario;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.sexoBiologico = sexoBiologico;
        this.alturaCm = alturaCm;
    }
}
