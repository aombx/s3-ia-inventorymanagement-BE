package nl.fontys.s3.s3iainventorymanagement.business.impl;
import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.ProductService;
import nl.fontys.s3.s3iainventorymanagement.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.ProductMapper;
import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import nl.fontys.s3.s3iainventorymanagement.presistance.ProductRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.ProductEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product createProduct(Product product) {
        ProductEntity entity = ProductMapper.toEntityFromDomain(product);
        ProductEntity savedEntity = productRepository.save(entity);
        return ProductMapper.toDomainFromEntity(savedEntity);
    }

    @Override
    public Product updateProduct(Product product) {
        getProduct(product.getCode());
        ProductEntity entity = ProductMapper.toEntityFromDomain(product);
        ProductEntity updatedEntity = productRepository.save(entity);
        return ProductMapper.toDomainFromEntity(updatedEntity);
    }


    @Override
    public Product getProduct(String code) {
        return productRepository.findByCode(code)
                .map(ProductMapper::toDomainFromEntity)
                .orElseThrow(() -> new ProductNotFoundException("Product with code " + code + " not found"));
    }

    @Override
    public List<Product> getProducts() {
        return productRepository.findAll().stream()
                .map(ProductMapper::toDomainFromEntity)
                .collect(Collectors.toList());
    }

//    @Override
//    public void deleteProduct(String code) {
//        ProductEntity entity = productRepository.findByCode(code)
//                .orElseThrow(() -> new ProductNotFoundException("Product with code " + code + " not found"));
//        productRepository.delete(entity);
//    }
    @Override
    public void deleteProduct(String code) {
        ProductEntity entity = productRepository.findByCode(code)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with code: " + code));
        productRepository.deleteByCode(code); // Use deleteByCode here
    }

}
