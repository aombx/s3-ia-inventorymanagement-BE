package nl.fontys.s3.s3iainventorymanagement.business.impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.InventoryService;
import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import nl.fontys.s3.s3iainventorymanagement.exception.InventoryNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.persistence.InventoryRepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class InventoryServiceImpl implements InventoryService {
    private static final String PRODUCT_NOT_FOUND = "Product with code ";
    private static final String DOES_NOT_EXIST = " does not exist";
    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;

    @Override
    public Inventory addInventory(Inventory inventory) {
        if (!productRepository.existsByCode(inventory.getProductCode())) {
            throw new ProductNotFoundException(PRODUCT_NOT_FOUND + inventory.getProductCode() + DOES_NOT_EXIST);
        }
        return inventoryRepository.save(inventory);
    }

    @Override
    public Inventory updateInventory(Inventory inventory) {
        inventoryRepository.findById(inventory.getId())
                .orElseThrow(() -> new InventoryNotFoundException("Inventory with ID " + inventory.getId() + " not found"));
        return inventoryRepository.update(inventory);
    }

    @Override
    public List<Inventory> getInventoriesByProductCode(String productCode) {
        List<Inventory> inventories = inventoryRepository.findByProductCode(productCode);

        if (inventories.isEmpty()) {
            throw new InventoryNotFoundException("No inventories found for product code " + productCode);
        }

        return inventories;
    }


    @Override
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }
    //Delete a single location
    @Override
    public void deleteInventory(Long id) {
        if (!inventoryRepository.existsById(id)) {
            throw new InventoryNotFoundException("Inventory with ID " + id + " not found");
        }
        inventoryRepository.deleteById(id);
    }

    // Delete all inventory records associated with the product code
    @Override
    public void deleteInventoriesByProductCode(String productCode) {
        if (!productRepository.existsByCode(productCode)) {
            throw new ProductNotFoundException(PRODUCT_NOT_FOUND + productCode + DOES_NOT_EXIST);
        }
        inventoryRepository.deleteByProductCode(productCode);
    }

    @Override
    public int getTotalQuantityByProductCode(String productCode) {
        if (!productRepository.existsByCode(productCode)) {
            throw new ProductNotFoundException(PRODUCT_NOT_FOUND + productCode + DOES_NOT_EXIST);
        }
        return inventoryRepository.findByProductCode(productCode)
                .stream()
                .mapToInt(Inventory::getQuantity)
                .sum();
    }

    @Override
    public Page<Inventory> getInventories(String productCode, String location, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        return inventoryRepository.findPaginatedAndFiltered(productCode, location, startDate, endDate, pageable);
    }

}
