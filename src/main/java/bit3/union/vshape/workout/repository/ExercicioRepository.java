package bit3.union.vshape.workout.repository;

import bit3.union.vshape.workout.domain.Exercicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repositório para operações de persistência de Exercicio.
 */
@Repository
public interface ExercicioRepository extends JpaRepository<Exercicio, UUID> {

    /**
     * Busca todos os exercícios padrão do sistema.
     *
     * @return lista de exercícios padrão
     */
    List<Exercicio> findByPadraoTrue();

    /**
     * Busca exercícios por músculo alvo.
     *
     * @param musculoAlvo músculo alvo
     * @return lista de exercícios
     */
    List<Exercicio> findByMusculoAlvoIgnoreCase(String musculoAlvo);

    /**
     * Busca exercícios por equipamento.
     *
     * @param equipamento equipamento
     * @return lista de exercícios
     */
    List<Exercicio> findByEquipamentoIgnoreCase(String equipamento);
}
