package ecommerce.cankat.repository;

import ecommerce.cankat.model.Brand;
import ecommerce.cankat.model.Category;
import ecommerce.cankat.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String>, JpaSpecificationExecutor<Product> {
    List<Product> findByActiveTrue();
    List<Product> findByBrandAndActiveTrue(Brand brand);
    List<Product> findByCategoryAndActiveTrue(Category category);
    List<Product> findByBrandAndActiveFalse(Brand brand);
    List<Product> findByCategoryAndActiveFalse(Category category);
    List<Product> findByBrand(Brand brand);
    List<Product> findByCategory(Category category);
}
