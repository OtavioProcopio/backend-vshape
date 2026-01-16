package bit3.union.vshape.diet.repository;

import bit3.union.vshape.diet.domain.UsuarioDieta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositório para operações de persistência de UsuarioDieta.
 */
@Repository
public interface UsuarioDietaRepository extends JpaRepository<UsuarioDieta, UUID> {

    /**
     * Busca todas as dietas de um usuário.
     *
     * @param usuarioId ID do usuário
     * @return lista de dietas do usuário
     */
    @Query("SELECT ud FROM UsuarioDieta ud WHERE ud.usuario.id = :usuarioId")
    List<UsuarioDieta> findByUsuarioId(@Param("usuarioId") UUID usuarioId);

    /**
     * Busca dietas ativas de um usuário.
     *
     * @param usuarioId ID do usuário
     * @return lista de dietas ativas
     */
    @Query("SELECT ud FROM UsuarioDieta ud WHERE ud.usuario.id = :usuarioId AND ud.ativa = true")
    List<UsuarioDieta> findByUsuarioIdAndAtivaTrue(@Param("usuarioId") UUID usuarioId);

    /**
     * Verifica se um usuário já possui uma dieta específica.
     *
     * @param usuarioId ID do usuário
     * @param dietaId ID da dieta
     * @return Optional com UsuarioDieta se existir
     */
    @Query("SELECT ud FROM UsuarioDieta ud WHERE ud.usuario.id = :usuarioId AND ud.dieta.id = :dietaId")
    Optional<UsuarioDieta> findByUsuarioIdAndDietaId(@Param("usuarioId") UUID usuarioId, @Param("dietaId") UUID dietaId);

    /**
     * Desativa todas as dietas ativas do usuário para garantir unicidade.
     *
     * @param usuarioId ID do usuário
     * @return quantidade de registros atualizados
     */
    @Modifying(clearAutomatically = true)
    @Query("UPDATE UsuarioDieta ud SET ud.ativa = false WHERE ud.usuario.id = :usuarioId AND ud.ativa = true")
    int desativarDietasAtivas(@Param("usuarioId") UUID usuarioId);
}
