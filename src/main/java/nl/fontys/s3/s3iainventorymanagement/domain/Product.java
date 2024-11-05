package nl.fontys.s3.s3iainventorymanagement.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private long id;
    private String code;
    private String name;
    private double price;
    private String description;
    private String category;
}
