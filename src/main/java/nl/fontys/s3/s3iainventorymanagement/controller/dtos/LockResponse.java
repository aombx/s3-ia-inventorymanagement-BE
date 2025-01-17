package nl.fontys.s3.s3iainventorymanagement.controller.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LockResponse {
    private Long itemId;
    private String user;
    private boolean success;
    private String action; // LOCK or UNLOCK
}

