package ecommerce.cankat.dto;

import ecommerce.cankat.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserUpdateResponseDTO {

    private String id;
    private String firstName;
    private String lastname;
    private String email;
    private Role role;
    private Boolean active;

    private String accessToken;
    private String refreshToken;
    private Instant refreshTokenExpiry;

}
