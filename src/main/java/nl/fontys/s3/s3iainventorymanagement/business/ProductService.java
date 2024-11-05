package nl.fontys.s3.s3iainventorymanagement.business;

import nl.fontys.s3.s3iainventorymanagement.domain.Product;

import java.util.List;

public interface ProductService {
    public Product createProduct(Product product);
    public Product updateProduct(Product product);
    public Product getProduct(String code);
    public List<Product> getProducts();
    public void deleteProduct(String code);
}