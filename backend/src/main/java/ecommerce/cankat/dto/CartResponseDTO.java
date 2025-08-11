package ecommerce.cankat.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartResponseDTO extends BaseDTO{

    private String id;
    private UserResponseDTO userResponseDTO;
    private List<CartItemResponseDTO> cartItems;

}
