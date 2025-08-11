package ecommerce.cankat.service.impl;

import ecommerce.cankat.exception.BrandNotFound;
import ecommerce.cankat.exception.CategoryNotFound;
import ecommerce.cankat.exception.InvalidProductStateException;
import ecommerce.cankat.exception.ProductNotFound;
import ecommerce.cankat.model.Brand;
import ecommerce.cankat.model.Category;
import ecommerce.cankat.model.Product;
import ecommerce.cankat.repository.BrandRepository;
import ecommerce.cankat.repository.CategoryRepository;
import ecommerce.cankat.repository.ProductRepository;
import ecommerce.cankat.service.ProductManagementService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductManagementServiceImpl implements ProductManagementService {

    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final ProductRepository productRepository;


    public ProductManagementServiceImpl(CategoryRepository categoryRepository, BrandRepository brandRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.brandRepository = brandRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    @Override
    public void activateProduct(String id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFound("Product not found with id: " + id));

        if(!product.getBrand().isActive()){
            throw new InvalidProductStateException("Cannot activate product. Brand is inactive.");
        }
        if(!product.getCategory().isActive()){
            throw new InvalidProductStateException("Cannot activate product. Category is inactive.");
        }

        product.setActive(true);
        productRepository.save(product);
    }

    @Transactional
    @Override
    public void deactivateProduct(String id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFound("Product not found with id: " + id));
        product.setActive(false);
        productRepository.save(product);
    }

    @Override
    public void deactivateProductsByCategory(String categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFound("Category not found with id: " + categoryId));
        List<Product> products = productRepository.findByCategoryAndActiveTrue(category);
        products.forEach(p -> p.setActive(false));
        productRepository.saveAll(products);
    }

    @Override
    public void activateProductsByCategory(String categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFound("Category not found with id: " + categoryId));
        List<Product> products = productRepository.findByCategoryAndActiveFalse(category);
        products.forEach(p -> {
            if (p.getBrand().isActive() && p.getCategory().isActive()) {
                p.setActive(true);
            }
        });
        productRepository.saveAll(products);
    }

    @Override
    public void deactivateProductsByBrand(String brandId) {
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new BrandNotFound("Brand not found with id: " + brandId));
        List<Product> products = productRepository.findByBrandAndActiveTrue(brand);
        products.forEach(p -> p.setActive(false));
        productRepository.saveAll(products);
    }

    @Override
    public void activateProductsByBrand(String brandId) {
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new BrandNotFound("Brand not found with id: " + brandId));
        List<Product> products = productRepository.findByBrandAndActiveFalse(brand);
        products.forEach(p -> {
            if (p.getBrand().isActive() && p.getCategory().isActive()) {
                p.setActive(true);
            }
        });
        productRepository.saveAll(products);
    }
}
