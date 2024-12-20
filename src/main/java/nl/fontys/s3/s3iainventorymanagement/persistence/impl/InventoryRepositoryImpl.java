package nl.fontys.s3.s3iainventorymanagement.persistence.impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import nl.fontys.s3.s3iainventorymanagement.exception.InventoryNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.persistence.InventoryJPARepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.InventoryRepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.ProductJPARepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.entity.InventoryEntity;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.InventoryMapper;
import nl.fontys.s3.s3iainventorymanagement.persistence.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class InventoryRepositoryImpl implements InventoryRepository {
    private static final String NOT_FOUND_SUFFIX = " not found";

    private final InventoryJPARepository inventoryJPARepository;
    private final ProductJPARepository productJPARepository;

    @Override
    public Inventory save(Inventory inventory) {
        ProductEntity product = productJPARepository.findByCode(inventory.getProductCode())
                .orElseThrow(() -> new IllegalArgumentException("Product with code " + inventory.getProductCode() + NOT_FOUND_SUFFIX));
        InventoryEntity entity = InventoryMapper.toEntityFromDomain(inventory, product);
        return InventoryMapper.toDomainFromEntity(inventoryJPARepository.save(entity));
    }

    @Override
    public Inventory update(Inventory inventory) {
        InventoryEntity existingEntity = inventoryJPARepository.findById(inventory.getId())
                .orElseThrow(() -> new InventoryNotFoundException("Inventory with ID " + inventory.getId() + NOT_FOUND_SUFFIX));
        ProductEntity productEntity = productJPARepository.findByCode(inventory.getProductCode())
                .orElseThrow(() -> new ProductNotFoundException("Product with code " + inventory.getProductCode() + NOT_FOUND_SUFFIX));
        existingEntity.setProduct(productEntity);
        existingEntity.setQuantity(inventory.getQuantity());
        existingEntity.setLocation(inventory.getLocation());
        existingEntity.setLastRestockedDate(inventory.getLastRestockedDate());
        return InventoryMapper.toDomainFromEntity(inventoryJPARepository.save(existingEntity));
    }

    @Override
    public List<Inventory> findByProductCode(String productCode) {
        return inventoryJPARepository.findAllByProductCode(productCode).stream()
                .map(InventoryMapper::toDomainFromEntity)
                .toList();
    }

    @Override
    public Optional<Inventory> findById(Long id) {
        return inventoryJPARepository.findById(id)
                .map(InventoryMapper::toDomainFromEntity);
    }

    @Override
    public List<Inventory> findAll() {
        return inventoryJPARepository.findAll().stream()
                .map(InventoryMapper::toDomainFromEntity)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        inventoryJPARepository.deleteById(id);
    }

    @Override
    public void deleteByProductCode(String productCode) {
        inventoryJPARepository.deleteByProductCode(productCode);
    }

    @Override
    public boolean existsById(Long id) {
        return inventoryJPARepository.existsById(id);
    }
    @Override
    public Page<Inventory> findPaginatedAndFiltered(String productCode, String location, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        Page<InventoryEntity> inventoryPage = inventoryJPARepository.findFiltered(productCode, location, startDate, endDate, pageable);
        return inventoryPage.map(InventoryMapper::toDomainFromEntity);
    }
}
