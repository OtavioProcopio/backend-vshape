package bit3.union.vshape.user.repository;

import bit3.union.vshape.user.domain.UserGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserGoalRepository extends JpaRepository<UserGoal, UUID> {
    
    List<UserGoal> findByUsuarioId(UUID usuarioId);

    Optional<UserGoal> findByUsuarioIdAndAtivoTrue(UUID usuarioId);
}
