package nl.fontys.s3.s3iainventorymanagement.business.impl;

import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import nl.fontys.s3.s3iainventorymanagement.exception.InventoryNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.persistence.InventoryRepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryServiceImplTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    private Inventory inventory1;
    private Inventory inventory2;


    @BeforeEach
    void setup() {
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
    void testGetInventoriesByProductCode_Success() {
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
    void testGetInventoriesByProductCode_NotFound() {
        // Arrange
        when(inventoryRepository.findByProductCode("P002")).thenReturn(List.of());

        // Act & Assert
        assertThrows(InventoryNotFoundException.class, () -> inventoryService.getInventoriesByProductCode("P002"));
        verify(inventoryRepository, times(1)).findByProductCode("P002");
    }

    @Test
    void testAddInventory_ProductExists() {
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
    void testAddInventory_ProductDoesNotExist() {
        // Arrange
        when(productRepository.existsByCode("P001")).thenReturn(false);

        // Act & Assert
        assertThrows(ProductNotFoundException.class, () -> inventoryService.addInventory(inventory1));
        verify(inventoryRepository, never()).save(any(Inventory.class));
    }


    @Test
    void testUpdateInventory_Success() {
        // Arrange
        when(inventoryRepository.findById(1L)).thenReturn(Optional.of(inventory1));

        when(inventoryRepository.update(any(Inventory.class))).thenReturn(inventory1);

        // Act
        Inventory updatedInventory = inventoryService.updateInventory(inventory1);

        // Assert
        assertNotNull(updatedInventory);
        assertEquals("P001", updatedInventory.getProductCode());
        verify(inventoryRepository, times(1)).update(any(Inventory.class));
    }

    @Test
    void testUpdateInventory_NotFound() {
        // Arrange
        when(inventoryRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(InventoryNotFoundException.class, () -> inventoryService.updateInventory(inventory1));

        verify(inventoryRepository, never()).update(any(Inventory.class));
    }

    @Test
    void testGetAllInventory() {
        // Arrange
        when(inventoryRepository.findAll()).thenReturn(List.of(inventory1, inventory2));

        // Act
        List<Inventory> allInventories = inventoryService.getAllInventory();

        // Assert
        assertNotNull(allInventories);
        assertEquals(2, allInventories.size());

        verify(inventoryRepository, times(1)).findAll();
    }

    @Test
    void testDeleteInventory_Success() {
        // Arrange
        when(inventoryRepository.existsById(1L)).thenReturn(true);
        doNothing().when(inventoryRepository).deleteById(1L);

        // Act
        inventoryService.deleteInventory(1L);

        // Assert
        verify(inventoryRepository).deleteById(1L);
    }

    @Test
    void testDeleteInventory_NotFound() {
        // Arrange
        when(inventoryRepository.existsById(3L)).thenReturn(false);

        // Act & Assert
        assertThrows(InventoryNotFoundException.class, () -> inventoryService.deleteInventory(3L));

        verify(inventoryRepository, never()).deleteById(anyLong());
    }

    @Test
    void testDeleteInventoriesByProductCode_ProductExists() {
        // Arrange
        when(productRepository.existsByCode("P001")).thenReturn(true);
        doNothing().when(inventoryRepository).deleteByProductCode("P001");

        // Act
        inventoryService.deleteInventoriesByProductCode("P001");

        // Assert
        verify(inventoryRepository).deleteByProductCode("P001");
    }

    @Test
    void testDeleteInventoriesByProductCode_ProductDoesNotExist() {
        // Arrange
        when(productRepository.existsByCode("P002")).thenReturn(false);

        // Act & Assert
        assertThrows(ProductNotFoundException.class, () -> inventoryService.deleteInventoriesByProductCode("P002"));

        verify(inventoryRepository, never()).deleteByProductCode(anyString());
    }
    @Test
    void testGetTotalQuantityByProductCode_Success() {
        // Arrange
        when(productRepository.existsByCode("P001")).thenReturn(true);
        when(inventoryRepository.findByProductCode("P001")).thenReturn(List.of(inventory1, inventory2));

        // Act
        int totalQuantity = inventoryService.getTotalQuantityByProductCode("P001");

        // Assert
        assertEquals(150, totalQuantity);  // 100 + 50 = 150
        verify(inventoryRepository, times(1)).findByProductCode("P001");
    }

    @Test
    void testGetTotalQuantityByProductCode_ProductNotFound() {
        // Arrange
        when(productRepository.existsByCode("P001")).thenReturn(false);

        // Act & Assert
        assertThrows(ProductNotFoundException.class, () -> inventoryService.getTotalQuantityByProductCode("P001"));
        verify(inventoryRepository, never()).findByProductCode(anyString());
    }

    @Test
    void testGetInventories_Paginated() {
        // Arrange
        Pageable pageable = mock(Pageable.class);
        when(inventoryRepository.findPaginatedAndFiltered("P001", "Warehouse A", null, null, pageable))
                .thenReturn(mock(Page.class));

        // Act
        Page<Inventory> page = inventoryService.getInventories("P001", "Warehouse A", null, null, pageable);

        // Assert
        assertNotNull(page);
        verify(inventoryRepository, times(1)).findPaginatedAndFiltered("P001", "Warehouse A", null, null, pageable);
    }

}