package ecommerce.cankat.dto;

import ecommerce.cankat.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDTO {

    private String id;
    private LocalDateTime orderDate;
    private double totalAmount;
    private OrderStatus status;
    private boolean active;

    private UserResponseDTO user;
    private List<OrderItemResponseDTO> orderItems;
    private List<PaymentResponseDTO> payments;

}
