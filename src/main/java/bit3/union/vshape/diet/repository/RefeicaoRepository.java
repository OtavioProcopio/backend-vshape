package bit3.union.vshape.diet.repository;

import bit3.union.vshape.diet.domain.Refeicao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repositório JPA para a entidade Refeicao.
 */
@Repository
public interface RefeicaoRepository extends JpaRepository<Refeicao, UUID> {

    /**
     * Busca todas as refeições padrão do sistema.
     */
    List<Refeicao> findByPadraoTrue();

    /**
     * Busca refeições por nome (case-insensitive).
     */
    List<Refeicao> findByNomeContainingIgnoreCase(String nome);
}
