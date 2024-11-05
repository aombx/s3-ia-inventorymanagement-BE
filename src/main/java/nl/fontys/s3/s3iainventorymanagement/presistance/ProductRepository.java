package nl.fontys.s3.s3iainventorymanagement.presistance;

import org.springframework.data.jpa.repository.JpaRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.ProductEntity;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    Optional<ProductEntity> findByCode(String code);
    void deleteByCode(String code);
    boolean existsByCode(String code);

}

