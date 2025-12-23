package bit3.union.vshape.user.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "user_body_records")
public class UserBodyRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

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

    public UserBodyRecord() {
    }

    public UserBodyRecord(User user, BigDecimal pesoKg) {
        this.user = user;
        this.pesoKg = pesoKg;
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

    public BigDecimal getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(BigDecimal pesoKg) {
        this.pesoKg = pesoKg;
    }

    public BigDecimal getCinturaCm() {
        return cinturaCm;
    }

    public void setCinturaCm(BigDecimal cinturaCm) {
        this.cinturaCm = cinturaCm;
    }

    public BigDecimal getQuadrilCm() {
        return quadrilCm;
    }

    public void setQuadrilCm(BigDecimal quadrilCm) {
        this.quadrilCm = quadrilCm;
    }

    public BigDecimal getPeitoCm() {
        return peitoCm;
    }

    public void setPeitoCm(BigDecimal peitoCm) {
        this.peitoCm = peitoCm;
    }

    public BigDecimal getBracoCm() {
        return bracoCm;
    }

    public void setBracoCm(BigDecimal bracoCm) {
        this.bracoCm = bracoCm;
    }

    public BigDecimal getPernaCm() {
        return pernaCm;
    }

    public void setPernaCm(BigDecimal pernaCm) {
        this.pernaCm = pernaCm;
    }

    public LocalDateTime getDataRegistro() {
        return dataRegistro;
    }

    public void setDataRegistro(LocalDateTime dataRegistro) {
        this.dataRegistro = dataRegistro;
    }
}
