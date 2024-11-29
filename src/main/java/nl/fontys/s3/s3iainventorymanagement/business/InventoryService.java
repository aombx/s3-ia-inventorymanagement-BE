package nl.fontys.s3.s3iainventorymanagement.business;

import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;

import java.util.List;

public interface InventoryService {
    Inventory addInventory(Inventory inventory);
    Inventory updateInventory(Inventory inventory);  // New update method
    List<Inventory> getInventoriesByProductCode(String productCode);
    List<Inventory> getAllInventory();
    void deleteInventory(Long id);
    void deleteInventoriesByProductCode(String productCode);
}
