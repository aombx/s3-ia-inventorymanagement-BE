package nl.fontys.s3.s3iainventorymanagement.presistance;

import org.springframework.data.jpa.repository.JpaRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.InventoryEntity;

import java.util.Optional;

public interface InventoryRepository extends JpaRepository<InventoryEntity, Long> {
    Optional<InventoryEntity> findByProductCode(String productCode);
}
