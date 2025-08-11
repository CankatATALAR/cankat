package ecommerce.cankat.service;

import ecommerce.cankat.dto.BrandResponseDTO;
import ecommerce.cankat.model.Brand;

import java.util.List;

public interface BrandQueryService {
    List<BrandResponseDTO> getAllBrands();
    BrandResponseDTO getBrandById(String id);
    Brand getBrandByIdEntity(String id);
    Brand getActiveBrandById(String id);
    boolean existsByName(String name);
}
