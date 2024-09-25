package nl.fontys.s3.s3iainventorymanagement.business.impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.ProductService;
import nl.fontys.s3.s3iainventorymanagement.business.domain.ProductDomain;
import nl.fontys.s3.s3iainventorymanagement.business.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.presistance.impl.FakeProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final FakeProductRepository productRepository = new FakeProductRepository();

    @Override
    public ProductDomain createProduct(ProductDomain product) {
        return productRepository.save(product);
    }

    @Override
    public ProductDomain updateProduct(ProductDomain product) {
        return productRepository.update(product);
    }

    @Override
    public ProductDomain getProduct(String code) {
        return productRepository.findByCode(code)
                .orElseThrow(() -> new ProductNotFoundException("Product with code " + code + " not found"));
    }

    @Override
    public List<ProductDomain> getProducts() {
        return productRepository.findAll();
    }

    @Override
    public void deleteProduct(String code) {
        getProduct(code);
        productRepository.deleteByCode(code);
    }
}