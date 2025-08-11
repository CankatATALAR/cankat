package ecommerce.cankat.service;

import ecommerce.cankat.dto.CategoryRequestDTO;
import ecommerce.cankat.dto.CategoryResponseDTO;

public interface CategoryCommandService {
    CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO);
    CategoryResponseDTO updateCategory(String id, CategoryRequestDTO categoryRequestDTO);
    void deactivateCategory(String id);
    void activateCategory(String id);
}
