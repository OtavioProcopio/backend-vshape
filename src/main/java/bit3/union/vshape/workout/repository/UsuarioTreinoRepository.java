package bit3.union.vshape.workout.repository;

import bit3.union.vshape.workout.domain.UsuarioTreino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositório para operações de persistência de UsuarioTreino.
 */
@Repository
public interface UsuarioTreinoRepository extends JpaRepository<UsuarioTreino, UUID> {

    /**
     * Busca todos os treinos de um usuário.
     *
     * @param usuarioId ID do usuário
     * @return lista de treinos do usuário
     */
    @Query("SELECT ut FROM UsuarioTreino ut WHERE ut.usuario.id = :usuarioId")
    List<UsuarioTreino> findByUsuarioId(@Param("usuarioId") UUID usuarioId);

    /**
     * Busca treinos ativos de um usuário.
     *
     * @param usuarioId ID do usuário
     * @return lista de treinos ativos
     */
    @Query("SELECT ut FROM UsuarioTreino ut WHERE ut.usuario.id = :usuarioId AND ut.ativo = true")
    List<UsuarioTreino> findByUsuarioIdAndAtivoTrue(@Param("usuarioId") UUID usuarioId);

    /**
     * Verifica se um usuário já possui um treino específico.
     *
     * @param usuarioId ID do usuário
     * @param treinoId ID do treino
     * @return Optional com UsuarioTreino se existir
     */
    @Query("SELECT ut FROM UsuarioTreino ut WHERE ut.usuario.id = :usuarioId AND ut.treino.id = :treinoId")
    Optional<UsuarioTreino> findByUsuarioIdAndTreinoId(@Param("usuarioId") UUID usuarioId, @Param("treinoId") UUID treinoId);

    /**
     * Desativa todos os treinos ativos do usuário para garantir unicidade.
     *
     * @param usuarioId ID do usuário
     * @return quantidade de registros atualizados
     */
    @Modifying(clearAutomatically = true)
    @Query("UPDATE UsuarioTreino ut SET ut.ativo = false WHERE ut.usuario.id = :usuarioId AND ut.ativo = true")
    int desativarTreinosAtivos(@Param("usuarioId") UUID usuarioId);
}
