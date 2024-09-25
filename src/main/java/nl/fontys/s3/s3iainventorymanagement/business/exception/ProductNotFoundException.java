package nl.fontys.s3.s3iainventorymanagement.business.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(String message) {
        super(message);
    }
}
