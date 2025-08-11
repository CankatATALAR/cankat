package ecommerce.cankat.service;

public interface ProductManagementService {

    void activateProduct(String id);
    void deactivateProduct(String id);
    void deactivateProductsByCategory(String categoryId);
    void activateProductsByCategory(String categoryId);
    void deactivateProductsByBrand(String brandId);
    void activateProductsByBrand(String brandId);
}
