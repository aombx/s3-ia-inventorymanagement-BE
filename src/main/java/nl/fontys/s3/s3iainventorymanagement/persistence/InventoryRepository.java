package nl.fontys.s3.s3iainventorymanagement.persistence;

import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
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
    Page<Inventory> findPaginatedAndFiltered(String productCode, String location, LocalDate startDate, LocalDate endDate, Pageable pageable);


}
