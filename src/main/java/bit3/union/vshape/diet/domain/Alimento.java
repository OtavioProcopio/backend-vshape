package bit3.union.vshape.diet.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidade que representa um alimento com informações nutricionais.
 * Valores nutricionais são baseados em 100g do alimento.
 */
@Entity
@Table(name = "alimentos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Alimento {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Nome do alimento.
     * Exemplo: "Peito de Frango", "Arroz Integral", "Batata Doce"
     */
    @NotBlank(message = "Nome do alimento é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    /**
     * Calorias por 100g do alimento (kcal).
     */
    @Min(value = 0, message = "Calorias devem ser maior ou igual a 0")
    @Column(nullable = false)
    private Integer kcalPor100g;

    /**
     * Proteínas por 100g do alimento (gramas).
     */
    @Min(value = 0, message = "Proteínas devem ser maior ou igual a 0")
    @Column(nullable = false)
    private Double proteinaPor100g;

    /**
     * Carboidratos por 100g do alimento (gramas).
     */
    @Min(value = 0, message = "Carboidratos devem ser maior ou igual a 0")
    @Column(nullable = false)
    private Double carboidratoPor100g;

    /**
     * Gorduras por 100g do alimento (gramas).
     */
    @Min(value = 0, message = "Gorduras devem ser maior ou igual a 0")
    @Column(nullable = false)
    private Double gorduraPor100g;

    /**
     * Categoria do alimento.
     * Exemplo: "Proteína", "Carboidrato", "Vegetal", "Fruta", "Gordura"
     */
    @Size(max = 50, message = "Categoria deve ter no máximo 50 caracteres")
    @Column(length = 50)
    private String categoria;

    /**
     * Indica se o alimento é padrão do sistema ou foi criado por usuário.
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean padrao = false;

    /**
     * Data e hora de criação do alimento.
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @PrePersist
    protected void onCreate() {
        if (criadoEm == null) {
            criadoEm = LocalDateTime.now();
        }
    }
}
