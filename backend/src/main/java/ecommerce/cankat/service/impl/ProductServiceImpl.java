package ecommerce.cankat.service.impl;

import ecommerce.cankat.dto.ProductFilterRequestDTO;
import ecommerce.cankat.dto.ProductRequestDTO;
import ecommerce.cankat.dto.ProductResponseDTO;
import ecommerce.cankat.exception.InvalidProductStateException;
import ecommerce.cankat.exception.ProductNotFound;
import ecommerce.cankat.model.Brand;
import ecommerce.cankat.model.Category;
import ecommerce.cankat.model.Product;
import ecommerce.cankat.repository.ProductRepository;
import ecommerce.cankat.service.*;
import ecommerce.cankat.specification.ProductSpecification;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductCommandService, ProductQueryService {

    private final ProductRepository productRepository;
    private final CategoryQueryService categoryQueryService;
    private final BrandQueryService brandQueryService;
    private final ModelMapper modelMapper;

    public ProductServiceImpl(ProductRepository productRepository, CategoryQueryService categoryQueryService, BrandQueryService brandQueryService, ModelMapper modelMapper) {
        this.productRepository = productRepository;
        this.categoryQueryService = categoryQueryService;
        this.brandQueryService = brandQueryService;
        this.modelMapper = modelMapper;
    }

    @Transactional
    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO){
        Category category = categoryQueryService.getActiveCategoryById(productRequestDTO.getCategoryId());
        Brand brand = brandQueryService.getActiveBrandById(productRequestDTO.getBrandId());

        Product product = modelMapper.map(productRequestDTO, Product.class);
        product.setCategory(category);
        product.setBrand(brand);
        product.setProductPhotos(
                null                // TODO
        );
        boolean isActive = category.isActive() && brand.isActive();
        product.setActive(isActive); // True only if brand and category are active

        Product savedProduct = productRepository.save(product);
        return modelMapper.map(savedProduct, ProductResponseDTO.class);
    }

    @Transactional
    @Override
    public ProductResponseDTO updateProduct(String id, ProductRequestDTO productRequestDTO){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFound("Product not found with id: " + id));

        Category category = categoryQueryService.getActiveCategoryById(productRequestDTO.getCategoryId());
        Brand brand = brandQueryService.getActiveBrandById(productRequestDTO.getBrandId());

        product.setName(productRequestDTO.getName());
        product.setDescription(productRequestDTO.getDescription());
        product.setPrice(productRequestDTO.getPrice());
        product.setStock(productRequestDTO.getStock());
        product.setCategory(category);
        product.setBrand(brand);

        boolean isActive = category.isActive() && brand.isActive();
        product.setActive(isActive);

        Product updatedProduct = productRepository.save(product);
        return modelMapper.map(updatedProduct, ProductResponseDTO.class);
    }

    /*@Transactional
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

    @Transactional
    @Override
    public void deactivateProductsByBrand(String brandId){
        Brand brand = brandQueryService.getBrandByIdEntity(brandId);
        List<Product> products = productRepository.findByBrandAndActiveTrue(brand);
        products.forEach(p -> p.setActive(false));
        productRepository.saveAll(products);
    }

    @Transactional
    @Override
    public void deactivateProductsByCategory(String categoryId){
        Category category = categoryQueryService.getCategoryByIdEntity(categoryId);
        List<Product> products = productRepository.findByCategoryAndActiveTrue(category);
        products.forEach(p -> p.setActive(false));
        productRepository.saveAll(products);
    }

    @Transactional
    @Override
    public void activateProductsByBrand(String brandId) {
        Brand brand = brandQueryService.getBrandByIdEntity(brandId);
        List<Product> products = productRepository.findByBrandAndActiveFalse(brand);
        products.forEach(p -> {
            // Check if the brand and category are active, if so, open the product
            if (p.getBrand().isActive() && p.getCategory().isActive()) {
                p.setActive(true);
            }
        });
        productRepository.saveAll(products);
    }

    @Transactional
    @Override
    public void activateProductsByCategory(String categoryId) {
        Category category = categoryQueryService.getCategoryByIdEntity(categoryId);
        List<Product> products = productRepository.findByCategoryAndActiveFalse(category);
        products.forEach(p -> {
            if (p.getBrand().isActive() && p.getCategory().isActive()) {
                p.setActive(true);
            }
        });
        productRepository.saveAll(products);
    }*/

    @Override
    public List<ProductResponseDTO> getAllProducts(){
        return productRepository.findAll().stream()
                .map(p -> modelMapper.map(p, ProductResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDTO> getAllActiveProducts(){
        return productRepository.findByActiveTrue().stream()
                .map(p -> modelMapper.map(p, ProductResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDTO getProductById(String id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFound("Product cannot found with id: " + id));

        if(!product.isActive()){
            throw new ProductNotFound("Product is inactive and not available with id: " + id);
        }

        return modelMapper.map(product, ProductResponseDTO.class);
    }

    @Override
    public List<ProductResponseDTO> getProductsByCategory(String categoryId){
        Category category = categoryQueryService.getCategoryByIdEntity(categoryId);
        List<Product> products = productRepository.findByCategoryAndActiveTrue(category);
        return products.stream()
                .map(p -> modelMapper.map(p, ProductResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDTO> getProductsByBrand(String brandId){
        Brand brand = brandQueryService.getBrandByIdEntity(brandId);
        List<Product> products = productRepository.findByBrandAndActiveTrue(brand);
        return products.stream()
                .map(p -> modelMapper.map(p, ProductResponseDTO.class))
                .collect(Collectors.toList());
    }

    public Product getProductByIdEntity(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFound("Product not found with id: " + id));
    }

    @Override
    public Page<ProductResponseDTO> getFilteredAndSortedProducts(ProductFilterRequestDTO productFilterRequestDTO){
        Specification<Product> specification = ProductSpecification.filterProducts(productFilterRequestDTO);

        Sort sort = Sort.unsorted();
        if(productFilterRequestDTO.getSortBy() != null){
            String sortField = switch (productFilterRequestDTO.getSortBy()){
                case PRICE -> "price";
                case RATING -> "rating";
                case SALES_COUNT -> "salesCount";
                case VIEW_COUNT -> "viewCount";
                case DISCOUNT_RATE -> "discountRate";
                case CREATED_AT -> "createdDate";
            };

            Sort.Direction direction = productFilterRequestDTO.getSortDirection() != null
                    ? productFilterRequestDTO.getSortDirection()
                    : Sort.Direction.ASC;

            sort = Sort.by(direction, sortField);
        }

        int page = productFilterRequestDTO.getPage() != null ? productFilterRequestDTO.getPage() : 0;
        int size = 20;

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Product> productPage = productRepository.findAll(specification, pageable);

        return productPage.map(product -> modelMapper.map(product, ProductResponseDTO.class));
    }

}
