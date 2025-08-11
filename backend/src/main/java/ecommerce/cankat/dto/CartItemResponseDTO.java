package ecommerce.cankat.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartItemResponseDTO extends BaseDTO{

    private String id;
    private Integer quantity;
    private Double priceAttAdd;
    private ProductResponseDTO productResponseDTO;

}
