package ecommerce.cankat.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponseDTO extends BaseDTO{

    private String id;
    private String name;
    private String description;
    private List<CategoryResponseDTO> children;

}
