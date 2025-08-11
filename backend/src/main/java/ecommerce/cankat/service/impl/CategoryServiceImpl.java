package ecommerce.cankat.service.impl;

import ecommerce.cankat.dto.CategoryRequestDTO;
import ecommerce.cankat.dto.CategoryResponseDTO;
import ecommerce.cankat.exception.CategoryNotFound;
import ecommerce.cankat.exception.DuplicateResourceException;
import ecommerce.cankat.exception.InvalidOperationException;
import ecommerce.cankat.model.Category;
import ecommerce.cankat.repository.CategoryRepository;
import ecommerce.cankat.service.CategoryCommandService;
import ecommerce.cankat.service.CategoryQueryService;
import ecommerce.cankat.service.ProductCommandService;
import ecommerce.cankat.service.ProductManagementService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryCommandService, CategoryQueryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;
    //private final ProductCommandService productCommandService;
    private final ProductManagementService productManagementService;

    public CategoryServiceImpl(CategoryRepository categoryRepository, ModelMapper modelMapper/*, ProductCommandService productCommandService*/, ProductManagementService productManagementService) {
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
        this.productManagementService = productManagementService;
        //this.productCommandService = productCommandService;
    }

    @Override
    public CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDto){
        if(categoryRepository.existsByName(categoryRequestDto.getName())){
            throw new DuplicateResourceException(
                    "Category with name '" + categoryRequestDto.getName() + "' already exists");
        }

        Category category = modelMapper.map(categoryRequestDto, Category.class);
        category.setActive(true);

        // If there is a parent category, set it
        if(categoryRequestDto.getParentId() != null){
            Category parent = categoryRepository.findById(categoryRequestDto.getParentId())
                    .orElseThrow(() -> new CategoryNotFound(
                            "Parent category not found with id: " + categoryRequestDto.getParentId()));
            category.setParent(parent);
        }

        Category savedCategory = categoryRepository.save(category);
        return modelMapper.map(savedCategory, CategoryResponseDTO.class);
    }

    @Override
    public CategoryResponseDTO updateCategory(String id, CategoryRequestDTO categoryRequestDTO){
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFound("Category not found with id: " + id));

        boolean isNameTakenByAnother = categoryRepository.existsByName(categoryRequestDTO.getName()) &&
                !category.getName().equalsIgnoreCase(categoryRequestDTO.getName());

        if (isNameTakenByAnother) {
            throw new DuplicateResourceException("Another category with name '" + categoryRequestDTO.getName()
                    + "' already exists");
        }

        category.setName(categoryRequestDTO.getName());
        category.setDescription(categoryRequestDTO.getDescription());

        if(categoryRequestDTO.getParentId() != null){
            Category parent = categoryRepository.findById(categoryRequestDTO.getParentId())
                    .orElseThrow(() -> new CategoryNotFound(
                            "Parent category not found with id: " + categoryRequestDTO.getParentId()));
            category.setParent(parent);
        } else {
            category.setParent(null);
        }

        Category updated = categoryRepository.save(category);
        return modelMapper.map(updated, CategoryResponseDTO.class);
    }

    @Override
    public void deactivateCategory(String id){
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFound("Category not found with id: " + id));
        category.setActive(false);
        categoryRepository.save(category);
        productManagementService.deactivateProductsByCategory(id);
    }

    @Override
    public void activateCategory(String id){
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFound("Category not found with id: " + id));
        category.setActive(true);
        categoryRepository.save(category);
        productManagementService.activateProductsByCategory(id);
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories(){
        List<Category> categories = categoryRepository.findAll();
        return categories.stream()
                .map(c -> modelMapper.map(c, CategoryResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponseDTO getCategoryById(String id){
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFound("Category not found with id: " + id));
        return modelMapper.map(category, CategoryResponseDTO.class);
    }

    @Override
    public boolean existsByName(String name){
        return categoryRepository.existsByName(name);
    }

    @Override
    public Category getActiveCategoryById(String id){
        return categoryRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new InvalidOperationException("Category is inactive or not found"));
    }

    @Override
    public Category getCategoryByIdEntity(String id){
        return categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFound("Category not found with id: " + id));
    }

}
