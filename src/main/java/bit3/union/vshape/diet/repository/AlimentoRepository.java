package bit3.union.vshape.diet.repository;

import bit3.union.vshape.diet.domain.Alimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repositório JPA para a entidade Alimento.
 */
@Repository
public interface AlimentoRepository extends JpaRepository<Alimento, UUID> {

    /**
     * Busca todos os alimentos padrão do sistema.
     */
    List<Alimento> findByPadraoTrue();

    /**
     * Busca alimentos por categoria.
     */
    List<Alimento> findByCategoria(String categoria);

    /**
     * Busca alimentos que contenham o nome especificado (case-insensitive).
     */
    @Query("SELECT a FROM Alimento a WHERE LOWER(a.nome) LIKE LOWER(CONCAT('%', :nome, '%'))")
    List<Alimento> findByNomeContaining(String nome);

    /**
     * Busca alimentos padrão por categoria.
     */
    List<Alimento> findByPadraoTrueAndCategoria(String categoria);
}
