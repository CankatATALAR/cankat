package ecommerce.cankat.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductPhotoResponseDTO extends BaseDTO{

    private String id;
    private String url;
    private String caption;
    private Boolean isMain;

}
