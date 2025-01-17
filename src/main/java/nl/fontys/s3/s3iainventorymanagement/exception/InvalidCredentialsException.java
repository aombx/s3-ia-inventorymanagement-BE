package nl.fontys.s3.s3iainventorymanagement.exception;

import org.springframework.http.HttpStatus;

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException(HttpStatus status, String message) {
        super(message);
    }
}
