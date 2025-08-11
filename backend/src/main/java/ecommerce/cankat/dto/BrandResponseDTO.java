package ecommerce.cankat.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BrandResponseDTO extends BaseDTO{

    private String id;
    private String name;
    private String description;
    private boolean active;

}
