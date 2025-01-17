package nl.fontys.s3.s3iainventorymanagement.domain;

import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Inventory {
    @Setter(AccessLevel.NONE)
    private long id;
    private String productCode;
    private int quantity;
    private String location;
    private LocalDate lastRestockedDate;

}
