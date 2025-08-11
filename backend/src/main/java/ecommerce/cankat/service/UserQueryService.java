package ecommerce.cankat.service;

import ecommerce.cankat.dto.UserResponseDTO;

import java.util.List;

public interface UserQueryService {
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO getUserById(String id);
    UserResponseDTO getUserByEmail(String email);
}
