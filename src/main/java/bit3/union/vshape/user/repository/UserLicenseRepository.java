package bit3.union.vshape.user.repository;

import bit3.union.vshape.user.domain.UserLicense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserLicenseRepository extends JpaRepository<UserLicense, UUID> {
    Optional<UserLicense> findByUserId(UUID userId);
}
