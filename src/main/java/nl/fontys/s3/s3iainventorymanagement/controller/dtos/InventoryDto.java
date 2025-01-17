package nl.fontys.s3.s3iainventorymanagement.controller.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryDto {
    private long id;
    private String productCode;
    private int quantity;
    private String location;
    private LocalDate lastRestockedDate;
}

