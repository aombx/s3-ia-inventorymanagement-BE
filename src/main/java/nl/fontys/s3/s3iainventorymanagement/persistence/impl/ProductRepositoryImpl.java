package nl.fontys.s3.s3iainventorymanagement.persistence.impl;

import lombok.RequiredArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.ProductMapper;
import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import nl.fontys.s3.s3iainventorymanagement.domain.dtos.ProductQuantityDTO;
import nl.fontys.s3.s3iainventorymanagement.exception.ProductNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.persistence.ProductJPARepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.ProductRepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {

    private final ProductJPARepository productJPARepository;

    @Override
    public Product save(Product product) {
        ProductEntity entity = ProductMapper.toEntityFromDomain(product);
        ProductEntity savedEntity = productJPARepository.save(entity);
        return ProductMapper.toDomainFromEntity(savedEntity);
    }

    @Override
    public Product update(Product product) {
        ProductEntity existingEntity = productJPARepository.findByCode(product.getCode())
                .orElseThrow(() -> new ProductNotFoundException("Product with code " + product.getCode() + " not found"));
        existingEntity.setName(product.getName());
        existingEntity.setDescription(product.getDescription());
        existingEntity.setCategory(product.getCategory());
        existingEntity.setPrice(product.getPrice());
        return ProductMapper.toDomainFromEntity(productJPARepository.save(existingEntity));
    }


    @Override
    public Optional<Product> findByCode(String code) {
        return productJPARepository.findByCode(code)
                .map(ProductMapper::toDomainFromEntity);
    }

    @Override
    public void deleteByCode(String code) {

        productJPARepository.deleteByCode(code);
    }

    @Override
    public List<Product> findAll() {
        return productJPARepository.findAll().stream()
                .map(ProductMapper::toDomainFromEntity)
                .toList();
    }

    @Override
    public boolean existsByCode(String code) {
        return productJPARepository.existsByCode(code);
    }



    @Override
    public Page<Product> search(String name, String code, Double minPrice, Double maxPrice, Pageable pageable) {
        Page<ProductEntity> productEntities = productJPARepository.searchProducts(name, code, minPrice, maxPrice, pageable);
        return productEntities.map(ProductMapper::toDomainFromEntity);
    }

    @Override
    public ProductQuantityDTO getProductQuantityByCode(String code) {
        return productJPARepository.getProductQuantityByCode(code);
    }

}
