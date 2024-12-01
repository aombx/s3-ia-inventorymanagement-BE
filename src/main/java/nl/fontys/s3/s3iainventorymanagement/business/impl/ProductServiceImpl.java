package nl.fontys.s3.s3iainventorymanagement.business.impl;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.ProductService;
import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import nl.fontys.s3.s3iainventorymanagement.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.presistance.InventoryRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {
    private static final String PRODUCT_CODE_MESSAGE = "Product with code ";

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    @Override
    public Product createProduct(Product product) {
        if (productRepository.existsByCode(product.getCode())) {
            throw new IllegalArgumentException(
                    PRODUCT_CODE_MESSAGE + product.getCode() + " already exists");
        }
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Product product) {
        getProduct(product.getCode());
        return productRepository.update(product);
    }

    @Override
    public Product getProduct(String code) {
        return productRepository.findByCode(code)
                .orElseThrow(() -> new ProductNotFoundException(
                        PRODUCT_CODE_MESSAGE + code + " not found"));
    }

    @Override
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @Transactional
    @Override
    public void deleteProduct(String code) {
        Product existingProduct = productRepository.findByCode(code)
                .orElseThrow(() -> new ProductNotFoundException(
                        PRODUCT_CODE_MESSAGE + code + " not found"));
        inventoryRepository.deleteByProductCode(code);
        productRepository.deleteByCode(existingProduct.getCode());
    }
}