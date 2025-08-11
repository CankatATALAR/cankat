package ecommerce.cankat.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDTO extends BaseDTO{

    private String id;
    private String name;
    private String description;
    private Double price;
    private Integer stock;
    private Boolean active;

    private CategoryResponseDTO categoryResponseDTO;

    private BrandResponseDTO brandResponseDTO;

    private List<ProductPhotoResponseDTO> productPhotosResponseDTO;

}
