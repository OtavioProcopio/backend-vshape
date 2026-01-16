package bit3.union.vshape.user.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidade que representa um registro corporal do usuário.
 * Armazena peso e medidas corporais para acompanhamento de evolução.
 */
@Entity
@Table(name = "user_body_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserBodyRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User usuario;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal pesoKg;

    @Column(precision = 5, scale = 2)
    private BigDecimal cinturaCm;

    @Column(precision = 5, scale = 2)
    private BigDecimal quadrilCm;

    @Column(precision = 5, scale = 2)
    private BigDecimal peitoCm;

    @Column(precision = 5, scale = 2)
    private BigDecimal bracoCm;

    @Column(precision = 5, scale = 2)
    private BigDecimal pernaCm;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dataRegistro;

    @PrePersist
    protected void onCreate() {
        dataRegistro = LocalDateTime.now();
    }

    /**
     * Construtor para criação de novo registro corporal.
     */
    public UserBodyRecord(User usuario, BigDecimal pesoKg) {
        this.usuario = usuario;
        this.pesoKg = pesoKg;
    }
}
