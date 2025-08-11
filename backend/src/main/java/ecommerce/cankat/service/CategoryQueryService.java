package ecommerce.cankat.service;

import ecommerce.cankat.dto.CategoryResponseDTO;
import ecommerce.cankat.model.Category;

import java.util.List;

public interface CategoryQueryService {
    List<CategoryResponseDTO> getAllCategories();
    CategoryResponseDTO getCategoryById(String id);
    Category getCategoryByIdEntity(String id);
    Category getActiveCategoryById(String id);
    boolean existsByName(String name);
}
