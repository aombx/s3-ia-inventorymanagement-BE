package nl.fontys.s3.s3iainventorymanagement.domain;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Setter(AccessLevel.NONE)
    private long id;
    private String code;
    private String name;
    private double price;
    private String description;
    private String category;
    private List<Inventory> inventories;
}
