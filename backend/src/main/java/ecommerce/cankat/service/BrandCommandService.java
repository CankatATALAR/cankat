package ecommerce.cankat.service;

import ecommerce.cankat.dto.BrandRequestDTO;
import ecommerce.cankat.dto.BrandResponseDTO;

public interface BrandCommandService {
    BrandResponseDTO createBrand(BrandRequestDTO brandRequestDTO);
    BrandResponseDTO updateBrand(String id, BrandRequestDTO brandRequestDTO);
    void deactivateBrand(String id);
    void activateBrand(String id);
}
