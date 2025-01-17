package nl.fontys.s3.s3iainventorymanagement.config.security.token;

public interface AccessTokenEncoder {
    String encode(AccessToken accessToken);
}
