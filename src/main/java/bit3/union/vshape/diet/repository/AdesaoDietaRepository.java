package bit3.union.vshape.diet.repository;

import bit3.union.vshape.diet.domain.AdesaoDieta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositório JPA para a entidade AdesaoDieta.
 */
@Repository
public interface AdesaoDietaRepository extends JpaRepository<AdesaoDieta, UUID> {

    /**
     * Busca histórico de adesão de um usuário.
     */
    List<AdesaoDieta> findByUserIdOrderByDataAdesaoDesc(UUID userId);

    /**
     * Busca adesões em um período.
     */
    List<AdesaoDieta> findByUserIdAndDataAdesaoBetweenOrderByDataAdesaoDesc(
        UUID userId, LocalDate dataInicio, LocalDate dataFim
    );

    /**
     * Verifica se já existe registro para o usuário em uma data.
     */
    Optional<AdesaoDieta> findByUserIdAndDataAdesao(UUID userId, LocalDate dataAdesao);

    /**
     * Calcula percentual médio de adesão em um período.
     */
    @Query("SELECT AVG(a.percentualAdesao) FROM AdesaoDieta a WHERE a.user.id = :userId " +
           "AND a.dataAdesao BETWEEN :dataInicio AND :dataFim")
    Double calcularMediaAdesao(UUID userId, LocalDate dataInicio, LocalDate dataFim);

    /**
     * Conta quantos dias seguiu a dieta em um período.
     */
    @Query("SELECT COUNT(a) FROM AdesaoDieta a WHERE a.user.id = :userId " +
           "AND a.dataAdesao BETWEEN :dataInicio AND :dataFim AND a.seguiuDieta = true")
    Long contarDiasSeguidos(UUID userId, LocalDate dataInicio, LocalDate dataFim);
}
