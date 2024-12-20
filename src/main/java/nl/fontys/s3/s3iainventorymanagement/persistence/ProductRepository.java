package nl.fontys.s3.s3iainventorymanagement.persistence;

import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findByCode(String code);
    Product update(Product product);
    void deleteByCode(String code);
    List<Product> findAll();
    boolean existsByCode(String code);
    Page<Product> search(String name, String code, Double minPrice, Double maxPrice, Pageable pageable);
}
