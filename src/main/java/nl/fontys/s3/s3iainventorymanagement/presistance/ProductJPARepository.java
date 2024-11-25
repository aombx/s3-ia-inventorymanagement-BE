package nl.fontys.s3.s3iainventorymanagement.presistance;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.ProductEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductJPARepository extends JpaRepository<ProductEntity, Long> {
    Optional<ProductEntity> findByCode(String code);
    @Modifying
    @Transactional
    @Query("DELETE FROM ProductEntity p WHERE p.code = :code")
    void deleteByCode(@Param("code") String code);
    boolean existsByCode(String code);

}

