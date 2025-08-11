package ecommerce.cankat.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductPhotoRequestDTO {

   @NotBlank(message = "Photo URL is required")
    private String url;

    private String caption;

    private Boolean isMain = false;

}
