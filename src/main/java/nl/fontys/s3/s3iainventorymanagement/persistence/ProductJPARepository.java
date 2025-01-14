package nl.fontys.s3.s3iainventorymanagement.persistence;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import nl.fontys.s3.s3iainventorymanagement.domain.dtos.ProductQuantityDTO;


import java.util.Optional;

public interface ProductJPARepository extends JpaRepository<ProductEntity, Long> {
    Optional<ProductEntity> findByCode(String code);
    @Modifying
    @Transactional
    @Query("DELETE FROM ProductEntity p WHERE p.code = :code")
    void deleteByCode(@Param("code") String code);
    boolean existsByCode(String code);

    @Query("SELECT p FROM ProductEntity p WHERE " +
            "(:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:code IS NULL OR LOWER(p.code) LIKE LOWER(CONCAT('%', :code, '%'))) AND " +
            "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
            "(:maxPrice IS NULL OR p.price <= :maxPrice)")
    Page<ProductEntity> searchProducts(
            @Param("name") String name,
            @Param("code") String category,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice,
            Pageable pageable);

    @Query("SELECT new nl.fontys.s3.s3iainventorymanagement.domain.dtos.ProductQuantityDTO(p.code, SUM(i.quantity)) " +
            "FROM ProductEntity p " +
            "JOIN InventoryEntity i ON i.product.id = p.id " +
            "WHERE p.code = :code " +
            "GROUP BY p.code")
    ProductQuantityDTO getProductQuantityByCode(@Param("code") String code);


}

