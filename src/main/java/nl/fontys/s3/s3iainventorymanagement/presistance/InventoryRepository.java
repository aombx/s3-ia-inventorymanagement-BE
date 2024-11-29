package nl.fontys.s3.s3iainventorymanagement.presistance;

import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;

import java.util.List;
import java.util.Optional;

public interface InventoryRepository {
    Inventory save(Inventory inventory);
    List<Inventory> findByProductCode(String productCode);
    Optional<Inventory> findById(Long id);
    List<Inventory> findAll();
    void deleteById(Long id);
    void deleteByProductCode(String productCode);
    boolean existsById(Long id);
    Inventory update(Inventory inventory);

    }
