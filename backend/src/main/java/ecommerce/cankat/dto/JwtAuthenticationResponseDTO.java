package ecommerce.cankat.dto;

import ecommerce.cankat.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
public class JwtAuthenticationResponseDTO {

    private String accessToken;
    private String refreshToken;
    private Instant refreshTokenExpiry;
    private UserInfo user;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserInfo {
        private String customerId;
        private String email;
        private String firstName;
        private String lastName;
    }

    public JwtAuthenticationResponseDTO(String accessToken, String refreshToken, Instant refreshTokenExpiry, UserInfo user) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.refreshTokenExpiry = refreshTokenExpiry;
        this.user = user;
    }

    /*public JwtAuthenticationResponseDTO(String accessToken, String requestRefreshToken) {
        this.accessToken = accessToken;
        this.refreshToken = requestRefreshToken;
    }*/
}
