package ecommerce.cankat.dto;

import ecommerce.cankat.enums.ProductSortField;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Sort;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductFilterRequestDTO {

    private String categoryId;
    private String brandId;
    private Double minPrice;
    private Double maxPrice;
    private Double minRating;
    private Double maxRating;

    private Integer page;

    private ProductSortField sortBy;
    private Sort.Direction sortDirection = Sort.Direction.DESC;

}
