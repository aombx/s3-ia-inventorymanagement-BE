package nl.fontys.s3.s3iainventorymanagement.persistence;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.entity.InventoryEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface InventoryJPARepository extends JpaRepository<InventoryEntity, Long> {
    @Modifying
    @Query("DELETE FROM InventoryEntity i WHERE i.product.code = :productCode")
    @Transactional
    void deleteByProductCode(@Param("productCode") String productCode);
    List<InventoryEntity> findAllByProductCode(String productCode);
    @Query("SELECT i FROM InventoryEntity i " +
            "WHERE (:productCode IS NULL OR LOWER(i.product.code) LIKE LOWER(CONCAT('%', :productCode, '%'))) " +
            "AND (:location IS NULL OR LOWER(i.location) LIKE LOWER(CONCAT('%', :location, '%'))) " +
            "AND (:startDate IS NULL OR i.lastRestockedDate >= :startDate) " +
            "AND (:endDate IS NULL OR i.lastRestockedDate <= :endDate)")
    Page<InventoryEntity> findFiltered(
            @Param("productCode") String productCode,
            @Param("location") String location,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            Pageable pageable
    );

}
