package nl.fontys.s3.s3iainventorymanagement.presistance;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.InventoryEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface InventoryJPARepository extends JpaRepository<InventoryEntity, Long> {
    @Modifying
    @Query("DELETE FROM InventoryEntity i WHERE i.product.code = :productCode")
    @Transactional
    void deleteByProductCode(@Param("productCode") String productCode);
    List<InventoryEntity> findAllByProductCode(String productCode);

}
