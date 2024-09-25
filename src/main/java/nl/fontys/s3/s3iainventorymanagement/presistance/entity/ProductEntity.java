package nl.fontys.s3.s3iainventorymanagement.presistance.entity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductEntity {

    private long id;
    private String code;
    private String name;
    private String description;
    private String category;
    private double price;
    private Integer quantity; //optional field if it is null it will count as 0
    private String location;
}
