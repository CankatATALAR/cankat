package ecommerce.cankat.service.impl;

import ecommerce.cankat.exception.TokenRefreshException;
import ecommerce.cankat.model.RefreshToken;
import ecommerce.cankat.model.User;
import ecommerce.cankat.repository.RefreshTokenRepository;
import ecommerce.cankat.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenServiceImpl {

    @Value("${app.jwtRefreshExpirationMs}")
    private Long refreshTokenDurationMs;

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserServiceImpl userServiceImpl;
    private final JwtTokenProvider jwtTokenProvider;

    public RefreshTokenServiceImpl(RefreshTokenRepository refreshTokenRepository, UserServiceImpl userServiceImpl, JwtTokenProvider jwtTokenProvider) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.userServiceImpl = userServiceImpl;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public RefreshToken createRefreshToken(String userId){
        User user = userServiceImpl.getUserByIdEntity(userId);

        // First, delete the old token if it belongs to the user
        refreshTokenRepository.findByUser(user)
                .ifPresent(refreshTokenRepository::delete);

        RefreshToken refreshToken = new RefreshToken();

        refreshToken.setUser(user);
        refreshToken.setExpiryDate(Instant.now().plusMillis(refreshTokenDurationMs));

        refreshToken.setRefreshToken(UUID.randomUUID().toString());

        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken verifyExpiration(RefreshToken refreshToken){
        if(refreshToken.getExpiryDate().isBefore(Instant.now())){
            refreshTokenRepository.delete(refreshToken);
            throw new TokenRefreshException(refreshToken.getRefreshToken(), "Refresh token expired. Please login again.");
        }
        return refreshToken;
    }

    public Optional<RefreshToken> findByToken(String token){
        return refreshTokenRepository.findByRefreshToken(token);
    }

    public Optional<RefreshToken> getRefreshTokenByUser(String userId){
        User user = userServiceImpl.getUserByIdEntity(userId);
        return refreshTokenRepository.findByUser(user);
    }

    public boolean refreshTokenExistsForUser(String userId){
        User user = userServiceImpl.getUserByIdEntity(userId);
        return refreshTokenRepository.findByUser(user).isPresent();
    }

    public int deleteByUserId(String userId){
        User user = userServiceImpl.getUserByIdEntity(userId);
        return refreshTokenRepository.deleteByUser(user);
    }

    public void deleteByToken(String token){
        refreshTokenRepository.deleteByRefreshToken(token);
    }
}
