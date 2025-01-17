package nl.fontys.s3.s3iainventorymanagement.config.security.token;

public interface AccessTokenDecoder {
    AccessToken decode(String accessTokenEncoded);
}