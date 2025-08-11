package ecommerce.cankat.dto;

import ecommerce.cankat.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminCreateRequestDTO {

    @NotBlank(message = "Name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Email(message = "Enter a valid email")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(
            regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,}$",
            message = "Şifre en az 6 karakterli olmalı ve en az bir harf ile bir rakam içermelidir"
    )
    private String password;

    @NotNull(message = "Active field is required")
    private Boolean active;

    @NotNull(message = "Role is required")
    private Role role;

}
