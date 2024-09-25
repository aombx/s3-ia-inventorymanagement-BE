package nl.fontys.s3.s3iainventorymanagement.business;

import nl.fontys.s3.s3iainventorymanagement.business.domain.ProductDomain;

import java.util.List;

public interface ProductService {
    public ProductDomain createProduct(ProductDomain product);
    public ProductDomain updateProduct(ProductDomain product);
    public ProductDomain getProduct(String code);
    public List<ProductDomain> getProducts();
    public void deleteProduct(String code);
}