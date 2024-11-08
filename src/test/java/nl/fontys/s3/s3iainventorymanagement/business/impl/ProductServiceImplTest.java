package nl.fontys.s3.s3iainventorymanagement.business.impl;

import nl.fontys.s3.s3iainventorymanagement.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.ProductMapper;
import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import nl.fontys.s3.s3iainventorymanagement.presistance.ProductRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.ProductEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;
    private ProductEntity productEntity;

    @BeforeEach
    void setUp() {
        // Initialize Product and ProductEntity
        product = Product.builder()
                .id(1L)
                .code("P001")
                .name("Sample Product")
                .price(100.0)
                .build();

        productEntity = ProductEntity.builder()
                .id(1L)
                .code("P001")
                .name("Sample Product")
                .price(100.0)
                .build();
    }

    @Test
    void testCreateProduct() {
        // Arrange
        when(productRepository.save(any(ProductEntity.class))).thenReturn(productEntity);

        // Act
        Product createdProduct = productService.createProduct(product);

        // Assert
        assertNotNull(createdProduct);
        assertEquals("P001", createdProduct.getCode());
        verify(productRepository, times(1)).save(any(ProductEntity.class));
    }

    @Test
    void testGetProductByCode() {
        // Arrange
        when(productRepository.findByCode("P001")).thenReturn(Optional.of(productEntity));

        // Act
        Product foundProduct = productService.getProduct("P001");

        // Assert
        assertNotNull(foundProduct);
        assertEquals("P001", foundProduct.getCode());
        verify(productRepository, times(1)).findByCode("P001");
    }

    @Test
    void testGetProductByCode_NotFound() {
        // Arrange
        when(productRepository.findByCode("P002")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ProductNotFoundException.class, () -> productService.getProduct("P002"));
        verify(productRepository, times(1)).findByCode("P002");
    }

    @Test
    void testUpdateProduct() {
        // Arrange
        when(productRepository.findByCode("P001")).thenReturn(Optional.of(productEntity));
        when(productRepository.save(any(ProductEntity.class))).thenReturn(productEntity);

        // Act
        Product updatedProduct = productService.updateProduct(product);

        // Assert
        assertNotNull(updatedProduct);
        assertEquals("P001", updatedProduct.getCode());
        verify(productRepository, times(1)).save(any(ProductEntity.class));
    }

    @Test
    void testDeleteProduct() {
        // Arrange
        when(productRepository.findByCode("P001")).thenReturn(Optional.of(productEntity));
        doNothing().when(productRepository).deleteByCode("P001");

        // Act
        productService.deleteProduct("P001");

        // Assert
        verify(productRepository, times(1)).deleteByCode("P001");
    }
}
