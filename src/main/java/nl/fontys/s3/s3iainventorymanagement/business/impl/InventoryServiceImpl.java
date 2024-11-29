package nl.fontys.s3.s3iainventorymanagement.business.impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.InventoryService;
import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import nl.fontys.s3.s3iainventorymanagement.exception.InventoryNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.presistance.InventoryRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;

    @Override
    public Inventory addInventory(Inventory inventory) {
        if (!productRepository.existsByCode(inventory.getProductCode())) {
            throw new ProductNotFoundException("Product with code " + inventory.getProductCode() + " does not exist");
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
            throw new ProductNotFoundException("Product with code " + productCode + " does not exist");
        }

        inventoryRepository.deleteByProductCode(productCode);
    }
}
