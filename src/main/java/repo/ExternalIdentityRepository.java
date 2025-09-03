package repo;

import domain.ExternalIdentity;
import domain.ExternalIdentity.Provider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ExternalIdentityRepository extends JpaRepository<ExternalIdentity, UUID> {
    Optional<ExternalIdentity> findByProviderAndProviderUserId(Provider provider, String providerUserId);
}
