package nl.fontys.s3.s3iainventorymanagement.config.security.token;

public interface AccessToken {
    String getSubject();

    Long getUserId();

    String getRole();

    boolean hasRole(String roleName);
}
