package ecommerce.cankat.service.impl;

import ecommerce.cankat.dto.BrandRequestDTO;
import ecommerce.cankat.dto.BrandResponseDTO;
import ecommerce.cankat.exception.BrandNotFound;
import ecommerce.cankat.exception.DuplicateResourceException;
import ecommerce.cankat.exception.InvalidOperationException;
import ecommerce.cankat.model.Brand;
import ecommerce.cankat.repository.BrandRepository;
import ecommerce.cankat.service.BrandCommandService;
import ecommerce.cankat.service.BrandQueryService;
import ecommerce.cankat.service.ProductCommandService;
import ecommerce.cankat.service.ProductManagementService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BrandServiceImpl implements BrandCommandService, BrandQueryService{

    private final BrandRepository brandRepository;
    private final ModelMapper modelMapper;
    //private final ProductCommandService productCommandService;
    private final ProductManagementService productManagementService;

    public BrandServiceImpl(BrandRepository brandRepository, ModelMapper modelMapper/*, ProductCommandService productCommandService*/, ProductManagementService productManagementService) {
        this.brandRepository = brandRepository;
        this.modelMapper = modelMapper;
        //this.productCommandService = productCommandService;
        this.productManagementService = productManagementService;
    }

    @Override
    public BrandResponseDTO createBrand(BrandRequestDTO brandRequestDTO){
        if(brandRepository.existsByName(brandRequestDTO.getName())){
            throw new DuplicateResourceException("Brand with name '" + brandRequestDTO.getName() + "' already exists");
        }

        Brand brand = modelMapper.map(brandRequestDTO, Brand.class);

        brand.setActive(true);

        Brand save = brandRepository.save(brand);
        return modelMapper.map(save, BrandResponseDTO.class);
    }

    @Override
    public BrandResponseDTO updateBrand(String id, BrandRequestDTO brandRequestDTO){
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new BrandNotFound("Brand not found"));

        boolean isNameTakenByAnother = brandRepository.existsByName(brandRequestDTO.getName()) &&
                !brand.getName().equalsIgnoreCase(brandRequestDTO.getName());

        if(isNameTakenByAnother){
            throw new DuplicateResourceException("Another brand with name '" + brandRequestDTO.getName()
                    + "' already exists");
        }

        brand.setName(brandRequestDTO.getName());
        brand.setDescription(brandRequestDTO.getDescription());
        Brand updated = brandRepository.save(brand);

        return modelMapper.map(updated, BrandResponseDTO.class);
    }

    @Override
    public void deactivateBrand(String id){
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new BrandNotFound("Brand not found with id: " + id));
        brand.setActive(false);
        brandRepository.save(brand);
        productManagementService.deactivateProductsByBrand(id);
    }

    @Override
    public void activateBrand(String id){
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new BrandNotFound("Brand not found with id: " + id));
        brand.setActive(true);
        brandRepository.save(brand);
        productManagementService.activateProductsByBrand(id);
    }

    @Override
    public List<BrandResponseDTO> getAllBrands(){
        List<Brand> brands = brandRepository.findAll();
        return brands.stream()
                .map(b -> modelMapper.map(b, BrandResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public BrandResponseDTO getBrandById(String id){
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new BrandNotFound("Brand not found with id: " + id));
        return modelMapper.map(brand, BrandResponseDTO.class);
    }

    @Override
    public boolean existsByName(String name){
        return brandRepository.existsByName(name);
    }

    @Override
    public Brand getActiveBrandById(String id){
        return brandRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new InvalidOperationException("Brand is inactive or not found"));
    }

    @Override
    public Brand getBrandByIdEntity(String id){
        return brandRepository.findById(id)
                .orElseThrow(() -> new BrandNotFound("Brand not found with id: " + id));
    }

}
