package ecommerce.cankat.controller;

import ecommerce.cankat.dto.AdminUpdateUserRequestDTO;
import ecommerce.cankat.dto.AdminUserCreateRequestDTO;
import ecommerce.cankat.dto.UserResponseDTO;
import ecommerce.cankat.dto.UserUpdateRequestDTO;
import ecommerce.cankat.service.impl.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserServiceImpl userServiceImpl;

    public UserController(UserServiceImpl userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> createUserByAdmin(@Valid @RequestBody AdminUserCreateRequestDTO adminUserCreateRequestDTO) {
        return ResponseEntity.ok(userServiceImpl.createUserByAdmin(adminUserCreateRequestDTO));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userServiceImpl.getAllUsers());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable("id") String id) {
        return ResponseEntity.ok(userServiceImpl.getUserById(id));
    }

    @GetMapping("/email")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> getUserByEmail(@RequestParam String email) {
        return ResponseEntity.ok(userServiceImpl.getUserByEmail(email));
    }

    @PutMapping("/{id}")
    //@PreAuthorize("#id == authentication.principal.id")
    public ResponseEntity<UserResponseDTO> updateByUser(@PathVariable("id") String id,
                                                      @Valid @RequestBody UserUpdateRequestDTO userUpdateRequestDTO) {
        return ResponseEntity.ok(userServiceImpl.updateByUser(id, userUpdateRequestDTO));
    }

    @PutMapping
    @PreAuthorize("hashRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> updateUserByAdmin(@PathVariable("id") String id,
                                                             @Valid @RequestBody AdminUpdateUserRequestDTO adminUpdateUserRequestDTO){

        return ResponseEntity.ok(userServiceImpl.updateUserByAdmin(id, adminUpdateUserRequestDTO));

    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") String id) {
        userServiceImpl.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
