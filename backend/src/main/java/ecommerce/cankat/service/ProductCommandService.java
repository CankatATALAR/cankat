package ecommerce.cankat.service;

import ecommerce.cankat.dto.ProductRequestDTO;
import ecommerce.cankat.dto.ProductResponseDTO;

public interface ProductCommandService {

    ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO);
    ProductResponseDTO updateProduct(String id, ProductRequestDTO productRequestDTO);
    //void activateProduct(String id);
    //void deactivateProduct(String id);
    //void deactivateProductsByBrand(String brandId);
    //void deactivateProductsByCategory(String categoryId);
    //void activateProductsByBrand(String brandId);
    //void activateProductsByCategory(String categoryId);
}
