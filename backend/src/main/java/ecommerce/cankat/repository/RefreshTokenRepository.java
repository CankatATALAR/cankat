package ecommerce.cankat.repository;

import ecommerce.cankat.model.RefreshToken;
import ecommerce.cankat.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, String> {

    Optional<RefreshToken> findByRefreshToken(String refreshToken);

    Optional<RefreshToken> findByUser(User user);

    int deleteByUser(User user);

    @Modifying
    @Transactional
    void deleteByRefreshToken(String refreshToken);

}
