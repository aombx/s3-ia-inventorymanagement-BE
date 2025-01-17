package nl.fontys.s3.s3iainventorymanagement.domain.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductQuantityDTO {
    private String code;
    private Long totalQuantity;
}
