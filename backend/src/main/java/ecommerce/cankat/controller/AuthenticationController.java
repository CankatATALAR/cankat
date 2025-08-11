package ecommerce.cankat.controller;

import ecommerce.cankat.dto.*;
import ecommerce.cankat.service.impl.AuthenticationServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    private final AuthenticationServiceImpl authenticationServiceImpl;

    public AuthenticationController(AuthenticationServiceImpl authenticationServiceImpl) {
        this.authenticationServiceImpl = authenticationServiceImpl;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@Valid @RequestBody UserRegisterRequestDTO userRegisterRequestDTO){
        UserResponseDTO registeredUser = authenticationServiceImpl.register(userRegisterRequestDTO);
        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<JwtAuthenticationResponseDTO> login(@Valid @RequestBody UserLoginRequestDTO userLoginRequestDTO){
        JwtAuthenticationResponseDTO jwtResponse = authenticationServiceImpl.login(userLoginRequestDTO);
        return ResponseEntity.ok(jwtResponse);
    }

    /*@PutMapping("/update/{id}")
    @PreAuthorize("#id == authentication.principal.id") // Eğer güvenlik kontrolü yapıyorsanız
    public ResponseEntity<UserUpdateResponseDTO> updateByUser(@PathVariable String id,
                                                              @RequestBody @Valid UserUpdateRequestDTO userUpdateRequestDTO) {
        UserUpdateResponseDTO updatedUser = authenticationService.updateByUser(id, userUpdateRequestDTO);
        return ResponseEntity.ok(updatedUser);
    }*/

    @PostMapping("/refresh-token")
    public ResponseEntity<JwtAuthenticationResponseDTO> refreshToken(
            @Valid @RequestBody RefreshTokenRequestDTO refreshTokenRequestDTO){
        JwtAuthenticationResponseDTO jwtResponse = authenticationServiceImpl.refreshToken(refreshTokenRequestDTO);
        return ResponseEntity.ok(jwtResponse);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody RefreshTokenRequestDTO refreshTokenRequestDTO){
        authenticationServiceImpl.logout(refreshTokenRequestDTO.getRefreshToken());
        return ResponseEntity.ok("Logout successful.");
    }

}
