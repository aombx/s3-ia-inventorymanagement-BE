package nl.fontys.s3.s3iainventorymanagement.business.impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.InventoryService;
import nl.fontys.s3.s3iainventorymanagement.exception.InventoryNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.InventoryMapper;
import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import nl.fontys.s3.s3iainventorymanagement.presistance.InventoryRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.ProductRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.InventoryEntity;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;

    private static final String NOT_FOUND_MESSAGE = " not found";

    @Override
    public Inventory addInventory(Inventory inventory) {
        if (!productRepository.existsByCode(inventory.getProductCode())) {
            throw new ProductNotFoundException("Product with code " + inventory.getProductCode() + " does not exist");
        }
        InventoryEntity entity = InventoryMapper.toEntityFromDomain(inventory);
        InventoryEntity savedEntity = inventoryRepository.save(entity);
        return InventoryMapper.toDomainFromEntity(savedEntity);
    }

    @Override
    public Inventory updateInventory(Inventory inventory) {
        InventoryEntity existingEntity = inventoryRepository.findById(inventory.getId())
                .orElseThrow(() -> new InventoryNotFoundException("Inventory with ID " + inventory.getId() + NOT_FOUND_MESSAGE));
        existingEntity.setQuantity(inventory.getQuantity());
        existingEntity.setLocation(inventory.getLocation());
        existingEntity.setLastRestockedDate(inventory.getLastRestockedDate());
        InventoryEntity updatedEntity = inventoryRepository.save(existingEntity);
        return InventoryMapper.toDomainFromEntity(updatedEntity);
    }

    @Override
    public Inventory getInventoryByProductCode(String productCode) {
        return inventoryRepository.findByProductCode(productCode)
                .map(InventoryMapper::toDomainFromEntity)
                .orElseThrow(() -> new InventoryNotFoundException("Inventory for product code " + productCode + NOT_FOUND_MESSAGE));
    }

    @Override
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll().stream()
                .map(InventoryMapper::toDomainFromEntity)
                .toList();
    }

    @Override
    public void deleteInventory(Long id) {
        if (inventoryRepository.existsById(id)) {
            inventoryRepository.deleteById(id);
        } else {
            throw new InventoryNotFoundException("Inventory with id " + id + NOT_FOUND_MESSAGE);
        }
    }
}
