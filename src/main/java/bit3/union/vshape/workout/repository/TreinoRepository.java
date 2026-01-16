package bit3.union.vshape.workout.repository;

import bit3.union.vshape.shared.enums.UserGoalType;
import bit3.union.vshape.workout.domain.Treino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repositório para operações de persistência de Treino.
 */
@Repository
public interface TreinoRepository extends JpaRepository<Treino, UUID> {

    /**
     * Busca todos os treinos padrão do sistema.
     *
     * @return lista de treinos padrão
     */
    List<Treino> findByPadraoTrue();

    /**
     * Busca treinos padrão por objetivo.
     *
     * @param objetivo objetivo do treino
     * @return lista de treinos padrão
     */
    List<Treino> findByPadraoTrueAndObjetivo(UserGoalType objetivo);

    /**
     * Busca treinos personalizados de um usuário.
     *
     * @param usuarioId ID do usuário
     * @return lista de treinos personalizados
     */
    @Query("SELECT t FROM Treino t WHERE t.usuario.id = :usuarioId AND t.padrao = false")
    List<Treino> findByUsuarioId(@Param("usuarioId") UUID usuarioId);

    /**
     * Busca treinos personalizados de um usuário por objetivo.
     *
     * @param usuarioId ID do usuário
     * @param objetivo objetivo do treino
     * @return lista de treinos personalizados
     */
    @Query("SELECT t FROM Treino t WHERE t.usuario.id = :usuarioId AND t.padrao = false AND t.objetivo = :objetivo")
    List<Treino> findByUsuarioIdAndObjetivo(@Param("usuarioId") UUID usuarioId, @Param("objetivo") UserGoalType objetivo);
}
