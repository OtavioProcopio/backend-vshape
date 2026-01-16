package bit3.union.vshape.workout.repository;

import bit3.union.vshape.workout.domain.TreinoExecutado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Repositório JPA para a entidade TreinoExecutado.
 */
@Repository
public interface TreinoExecutadoRepository extends JpaRepository<TreinoExecutado, UUID> {

    /**
     * Busca histórico de treinos de um usuário.
     */
    List<TreinoExecutado> findByUserIdOrderByDataExecucaoDesc(UUID userId);

    /**
     * Busca treinos executados em um período.
     */
    List<TreinoExecutado> findByUserIdAndDataExecucaoBetweenOrderByDataExecucaoDesc(
        UUID userId, LocalDate dataInicio, LocalDate dataFim
    );

    /**
     * Conta quantos treinos o usuário fez em um período.
     */
    @Query("SELECT COUNT(t) FROM TreinoExecutado t WHERE t.user.id = :userId " +
           "AND t.dataExecucao BETWEEN :dataInicio AND :dataFim")
    Long contarTreinosNoPeriodo(UUID userId, LocalDate dataInicio, LocalDate dataFim);

    /**
     * Calcula média de sensação dos treinos em um período.
     */
    @Query("SELECT AVG(t.sensacao) FROM TreinoExecutado t WHERE t.user.id = :userId " +
           "AND t.dataExecucao BETWEEN :dataInicio AND :dataFim AND t.sensacao IS NOT NULL")
    Double calcularMediaSensacao(UUID userId, LocalDate dataInicio, LocalDate dataFim);
}
