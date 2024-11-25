package nl.fontys.s3.s3iainventorymanagement.business.impl;

import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import nl.fontys.s3.s3iainventorymanagement.exception.InventoryNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.presistance.InventoryRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class InventoryServiceImplTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    private Inventory inventory1;
    private Inventory inventory2;

    @BeforeEach
    public void setup() {
        inventory1 = Inventory.builder()
                .id(1L)
                .productCode("P001")
                .quantity(100)
                .location("Warehouse A")
                .build();

        inventory2 = Inventory.builder()
                .id(2L)
                .productCode("P001")
                .quantity(50)
                .location("Warehouse B")
                .build();
    }

    @Test
    public void testGetInventoriesByProductCode_Success() {
        // Arrange
        when(inventoryRepository.findByProductCode("P001")).thenReturn(List.of(inventory1, inventory2));

        // Act
        List<Inventory> inventories = inventoryService.getInventoriesByProductCode("P001");

        // Assert
        assertNotNull(inventories);
        assertEquals(2, inventories.size());
        verify(inventoryRepository, times(1)).findByProductCode("P001");
    }

    @Test
    public void testGetInventoriesByProductCode_NotFound() {
        // Arrange
        when(inventoryRepository.findByProductCode("P002")).thenReturn(List.of());

        // Act & Assert
        assertThrows(InventoryNotFoundException.class, () -> inventoryService.getInventoriesByProductCode("P002"));
        verify(inventoryRepository, times(1)).findByProductCode("P002");
    }

    @Test
    public void testAddInventory_ProductExists() {
        // Arrange
        when(productRepository.existsByCode("P001")).thenReturn(true);
        when(inventoryRepository.save(any(Inventory.class))).thenReturn(inventory1);

        // Act
        Inventory addedInventory = inventoryService.addInventory(inventory1);

        // Assert
        assertNotNull(addedInventory);
        assertEquals("P001", addedInventory.getProductCode());
        verify(inventoryRepository, times(1)).save(any(Inventory.class));
    }

    @Test
    public void testAddInventory_ProductDoesNotExist() {
        // Arrange
        when(productRepository.existsByCode("P001")).thenReturn(false);

        // Act & Assert
        assertThrows(ProductNotFoundException.class, () -> inventoryService.addInventory(inventory1));
        verify(inventoryRepository, never()).save(any(Inventory.class));
    }
}
