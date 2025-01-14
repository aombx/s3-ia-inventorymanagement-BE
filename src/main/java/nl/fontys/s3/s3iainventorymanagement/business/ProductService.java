package nl.fontys.s3.s3iainventorymanagement.business;

import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import nl.fontys.s3.s3iainventorymanagement.domain.dtos.ProductQuantityDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
     Product createProduct(Product product);
     Product updateProduct(Product product);
     Product getProduct(String code);
     List<Product> getProducts();
     void deleteProduct(String code);
     Page<Product> searchProducts(String name, String code, Double minPrice, Double maxPrice, int page, int size);
     ProductQuantityDTO getTotalQuantity(String code);

    }