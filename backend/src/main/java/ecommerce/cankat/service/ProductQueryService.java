package ecommerce.cankat.service;

import ecommerce.cankat.dto.ProductFilterRequestDTO;
import ecommerce.cankat.dto.ProductResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductQueryService {

    List<ProductResponseDTO> getAllProducts();
    List<ProductResponseDTO> getAllActiveProducts();
    ProductResponseDTO getProductById(String id);
    List<ProductResponseDTO> getProductsByBrand(String brandId);
    List<ProductResponseDTO> getProductsByCategory(String categoryId);
    Page<ProductResponseDTO> getFilteredAndSortedProducts(ProductFilterRequestDTO productFilterRequestDTO);
}
