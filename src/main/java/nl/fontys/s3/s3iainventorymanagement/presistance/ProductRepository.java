package nl.fontys.s3.s3iainventorymanagement.presistance;

import nl.fontys.s3.s3iainventorymanagement.domain.Product;


import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findByCode(String code);
//    @Modifying
//    @Query("DELETE FROM ProductEntity p WHERE p.code = :code")
//    void deleteByCode(@Param("code") String code);
    Product update(Product product);
    void deleteByCode(String code);
    List<Product> findAll();
    boolean existsByCode(String code);
}
