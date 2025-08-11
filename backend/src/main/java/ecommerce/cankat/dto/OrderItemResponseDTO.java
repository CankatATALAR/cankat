package ecommerce.cankat.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemResponseDTO {

    private String id;
    private Integer quantity;
    private Double priceAtPurchase;
    private ProductResponseDTO product;

}
