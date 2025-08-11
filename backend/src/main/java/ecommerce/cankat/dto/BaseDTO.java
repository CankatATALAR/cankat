package ecommerce.cankat.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BaseDTO {

    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;

}
