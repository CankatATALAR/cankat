package ecommerce.cankat.controller;

import ecommerce.cankat.dto.ProductRequestDTO;
import ecommerce.cankat.dto.ProductResponseDTO;
import ecommerce.cankat.service.ProductCommandService;
import ecommerce.cankat.service.ProductManagementService;
import ecommerce.cankat.service.ProductQueryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductCommandService productCommandService;
    private final ProductManagementService productManagementService;
    private final ProductQueryService productQueryService;

    public ProductController(ProductCommandService productCommandService, ProductManagementService productManagementService, ProductQueryService productQueryService) {
        this.productCommandService = productCommandService;
        this.productManagementService = productManagementService;
        this.productQueryService = productQueryService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO productRequestDTO){
        ProductResponseDTO productResponseDTO = productCommandService.createProduct(productRequestDTO);
        return ResponseEntity.ok(productResponseDTO);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable String id,
                                                           @Valid @RequestBody ProductRequestDTO productRequestDTO){
        ProductResponseDTO productResponseDTO = productCommandService.updateProduct(id, productRequestDTO);
        return ResponseEntity.ok(productResponseDTO);
    }

    @PutMapping("/{id}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> activateProduct(@PathVariable String id){
        productManagementService.activateProduct(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/deactivate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deactivateProduct(@PathVariable String id){
        productManagementService.deactivateProduct(id);
        return ResponseEntity.noContent().build();
    }


}
