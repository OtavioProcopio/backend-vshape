package bit3.union.vshape.diet.repository;

import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.diet.domain.Dieta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repositório para operações de persistência de Dieta.
 */
@Repository
public interface DietaRepository extends JpaRepository<Dieta, UUID> {

    /**
     * Busca todas as dietas padrão do sistema.
     *
     * @return lista de dietas padrão
     */
    List<Dieta> findByPadraoTrue();

    /**
     * Busca dietas padrão por objetivo.
     *
     * @param objetivo objetivo da dieta
     * @return lista de dietas padrão
     */
    List<Dieta> findByPadraoTrueAndObjetivo(UserGoalType objetivo);

    /**
     * Busca dietas personalizadas de um usuário.
     *
     * @param usuarioId ID do usuário
     * @return lista de dietas personalizadas
     */
    @Query("SELECT d FROM Dieta d WHERE d.usuario.id = :usuarioId AND d.padrao = false")
    List<Dieta> findByUsuarioId(@Param("usuarioId") UUID usuarioId);

    /**
     * Busca dietas personalizadas de um usuário por objetivo.
     *
     * @param usuarioId ID do usuário
     * @param objetivo objetivo da dieta
     * @return lista de dietas personalizadas
     */
    @Query("SELECT d FROM Dieta d WHERE d.usuario.id = :usuarioId AND d.padrao = false AND d.objetivo = :objetivo")
    List<Dieta> findByUsuarioIdAndObjetivo(@Param("usuarioId") UUID usuarioId, @Param("objetivo") UserGoalType objetivo);
}
