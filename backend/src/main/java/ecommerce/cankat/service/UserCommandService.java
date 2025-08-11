package ecommerce.cankat.service;

import ecommerce.cankat.dto.AdminUpdateUserRequestDTO;
import ecommerce.cankat.dto.AdminUserCreateRequestDTO;
import ecommerce.cankat.dto.UserResponseDTO;
import ecommerce.cankat.dto.UserUpdateRequestDTO;

public interface UserCommandService {
    UserResponseDTO createUserByAdmin(AdminUserCreateRequestDTO adminUserCreateRequestDTO);
    UserResponseDTO updateByUser(String id, UserUpdateRequestDTO userUpdateRequestDTO);
    UserResponseDTO updateUserByAdmin(String id, AdminUpdateUserRequestDTO adminUpdateUserRequestDTO);
    void deleteUser(String id);
}
