package nl.fontys.s3.s3iainventorymanagement.domain;

import lombok.Builder;
import lombok.Data;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.Role;

@Data
@Builder
public class User {
    private long id;
    private String name;
    private String email;
    private String password;
    private Role role;
}
