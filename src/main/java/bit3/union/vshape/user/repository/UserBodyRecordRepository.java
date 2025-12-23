package bit3.union.vshape.user.repository;

import bit3.union.vshape.user.domain.UserBodyRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserBodyRecordRepository extends JpaRepository<UserBodyRecord, UUID> {
    
    List<UserBodyRecord> findByUserIdOrderByDataRegistroDesc(UUID userId);
    
    @Query("SELECT ubr FROM UserBodyRecord ubr WHERE ubr.user.id = :userId ORDER BY ubr.dataRegistro DESC LIMIT 1")
    Optional<UserBodyRecord> findLatestByUserId(UUID userId);
}
