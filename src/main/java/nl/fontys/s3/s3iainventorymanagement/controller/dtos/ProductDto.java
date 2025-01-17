package nl.fontys.s3.s3iainventorymanagement.controller.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    private long id;
    private String code;
    private String name;
    private double price;
    private String description;
    private String category;
    private List<InventoryDto> inventories;
}
