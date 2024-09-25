package nl.fontys.s3.s3iainventorymanagement.business.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDomain {
    private long id;
    private String code;
    private String name;
    private double price;
    private Integer quantity;
    private String location;

    public int getQuantity() {
        return quantity == null ? 0 : quantity;
    }
}
