package nl.fontys.s3.s3iainventorymanagement.business.impl;

import nl.fontys.s3.s3iainventorymanagement.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.InventoryMapper;
import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import nl.fontys.s3.s3iainventorymanagement.presistance.InventoryRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.ProductRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.InventoryEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@MockitoSettings(strictness = Strictness.LENIENT)
public class InventoryServiceImplTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    private Inventory inventory;
    private InventoryEntity inventoryEntity;

    @BeforeEach
    public void setup() {
        inventory = Inventory.builder()
                .id(1L)
                .productCode("P001")
                .quantity(100)
                .location("Warehouse A")
                .build();

        inventoryEntity = InventoryMapper.toEntityFromDomain(inventory);
    }

    @Test
    public void testAddInventory_ProductExists() {
        // Arrange
        when(productRepository.existsByCode("P001")).thenReturn(true);
        when(inventoryRepository.save(any(InventoryEntity.class))).thenReturn(inventoryEntity);

        // Act
        Inventory addedInventory = inventoryService.addInventory(inventory);

        // Assert
        assertNotNull(addedInventory);
        assertEquals("P001", addedInventory.getProductCode());
        verify(inventoryRepository, times(1)).save(any(InventoryEntity.class));
    }

    @Test
    public void testAddInventory_ProductDoesNotExist() {
        // Arrange
        doReturn(false).when(productRepository).existsByCode("P002");

        // Act & Assert
        assertThrows(ProductNotFoundException.class, () -> inventoryService.addInventory(inventory));
        verify(inventoryRepository, never()).save(any(InventoryEntity.class));
    }

    @Test
    public void testDeleteInventory() {
        // Arrange
        when(inventoryRepository.existsById(1L)).thenReturn(true);
        doNothing().when(inventoryRepository).deleteById(1L);

        // Act
        inventoryService.deleteInventory(1L);

        // Assert
        verify(inventoryRepository, times(1)).deleteById(1L);
    }
}
