//package nl.fontys.s3.s3iainventorymanagement.presistance.impl;
//
//import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
//import nl.fontys.s3.s3iainventorymanagement.presistance.InventoryRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public class InventoryRepositoryImpl implements InventoryRepository {
//    private List<Inventory> inventoryList = new ArrayList<>();  // Simulating database for now
//
//    @Override
//    public Inventory save(Inventory inventory) {
//        inventoryList.add(inventory);  // Simulating saving to the database
//        return inventory;
//    }
//
//    @Override
//    public Inventory update(Inventory inventory) {
//        Optional<Inventory> existingInventory = inventoryList.stream()
//                .filter(i -> i.getId() == inventory.getId())
//                .findFirst();
//
//        if (existingInventory.isPresent()) {
//            inventoryList.remove(existingInventory.get());
//            inventoryList.add(inventory);
//            return inventory;
//        }
//
//        throw new IllegalArgumentException("Inventory not found");
//    }
//
//    @Override
//    public void deleteById(long id) {
//        inventoryList.removeIf(i -> i.getId() == id);
//    }
//
//    @Override
//    public List<Inventory> findByProductCode(String productCode) {
//        List<Inventory> result = new ArrayList<>();
//        for (Inventory inventory : inventoryList) {
//            if (inventory.getProductCode().equals(productCode)) {
//                result.add(inventory);
//            }
//        }
//        return result;
//    }
//}
