package nl.fontys.s3.s3iainventorymanagement.business.impl;

import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import nl.fontys.s3.s3iainventorymanagement.domain.dtos.ProductQuantityDTO;
import nl.fontys.s3.s3iainventorymanagement.exception.ProductAlreadyExistsException;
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
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = Product.builder()
                .id(1L)
                .code("P001")
                .name("Sample Product")
                .price(100.0)
                .build();
    }

    @Test
    void testCreateProduct_Success() {
        when(productRepository.existsByCode("P001")).thenReturn(false);
        when(productRepository.save(any(Product.class))).thenReturn(product);

        Product createdProduct = productService.createProduct(product);

        assertNotNull(createdProduct);
        assertEquals("P001", createdProduct.getCode());
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void testCreateProduct_DuplicateCode() {
        // Arrange
        when(productRepository.existsByCode("P001")).thenReturn(true);

        // Act & Assert
        ProductAlreadyExistsException exception =
                assertThrows(ProductAlreadyExistsException.class,
                        () -> productService.createProduct(product));

        assertEquals("Product with code P001 already exists", exception.getMessage());
    }


    @Test
    void testGetProductByCode_Success() {
        when(productRepository.findByCode("P001")).thenReturn(Optional.of(product));

        Product foundProduct = productService.getProduct("P001");

        assertNotNull(foundProduct);
        assertEquals("P001", foundProduct.getCode());
    }

    @Test
    void testGetProductByCode_NotFound() {
        when(productRepository.findByCode("P002")).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> productService.getProduct("P002"));
    }
    @Test
    void testGetProducts() {
        // Arrange
        List<Product> products = List.of(product);
        when(productRepository.findAll()).thenReturn(products);

        // Act
        List<Product> result = productService.getProducts();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("P001", result.get(0).getCode());
        verify(productRepository).findAll();
    }

    @Test
    void testUpdateProduct_Success() {
        when(productRepository.findByCode("P001")).thenReturn(Optional.of(product));
        when(productRepository.update(any(Product.class))).thenReturn(product);

        Product updatedProduct = productService.updateProduct(product);

        assertNotNull(updatedProduct);
        assertEquals("P001", updatedProduct.getCode());
    }


    @Test
    void testDeleteProduct_Success() {
        // Arrange
        when(productRepository.findByCode("P001")).thenReturn(Optional.of(product));
        doNothing().when(inventoryRepository).deleteByProductCode("P001");
        doNothing().when(productRepository).deleteByCode("P001");

        // Act
        productService.deleteProduct("P001");

        // Assert
        verify(inventoryRepository).deleteByProductCode("P001");
        verify(productRepository).deleteByCode("P001");
    }

    @Test
    void testDeleteProduct_NotFound() {
        // Arrange
        when(productRepository.findByCode("P002")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ProductNotFoundException.class, () -> productService.deleteProduct("P002"));

        // Verify that no delete operations are performed
        verify(inventoryRepository, never()).deleteByProductCode(anyString());
        verify(productRepository, never()).deleteByCode(anyString());
    }

    @Test
    void testSearchProducts_Success() {
        // Arrange
        Pageable pageable = PageRequest.of(0, 10);
        when(productRepository.search("Sample", "P001", 50.0, 150.0, pageable))
                .thenReturn(mock(Page.class));

        // Act
        Page<Product> products = productService.searchProducts("Sample", "P001", 50.0, 150.0, 0, 10);

        // Assert
        assertNotNull(products);
        verify(productRepository).search("Sample", "P001", 50.0, 150.0, pageable);
    }

    @Test
    void testGetTotalQuantity_Success() {
        // Arrange
        ProductQuantityDTO productQuantityDTO = new ProductQuantityDTO("P001", 100L);
        when(productRepository.getProductQuantityByCode("P001")).thenReturn(productQuantityDTO);

        // Act
        ProductQuantityDTO result = productService.getTotalQuantity("P001");

        // Assert
        assertNotNull(result);
        assertEquals(100L, result.getTotalQuantity());
        verify(productRepository).getProductQuantityByCode("P001");
    }
}