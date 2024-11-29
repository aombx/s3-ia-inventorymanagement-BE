package nl.fontys.s3.s3iainventorymanagement.config.security.token.impl;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import nl.fontys.s3.s3iainventorymanagement.config.security.token.AccessToken;

@EqualsAndHashCode
@Getter
public class AccessTokenImpl implements AccessToken {
    private final String subject;
    private final Long userId;
    private final String role;

    public AccessTokenImpl(String subject, Long employeeId, String role) {
        this.subject = subject;
        this.userId = employeeId;
        this.role = role != null ? role : "";
    }

    @Override
    public boolean hasRole(String roleName) {
        return this.role != null && this.role.equals(roleName);
    }
}

