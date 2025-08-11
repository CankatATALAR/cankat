package ecommerce.cankat.dto;

import ecommerce.cankat.enums.PaymentMethod;
import ecommerce.cankat.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponseDTO extends BaseDTO{

    private String id;
    private LocalDateTime paymentDate;
    private Double amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;

}
