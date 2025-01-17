package nl.fontys.s3.s3iainventorymanagement.controller.mapper;

import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.ProductDto;
import nl.fontys.s3.s3iainventorymanagement.persistence.entity.ProductEntity;

import java.util.stream.Collectors;

public class ProductMapper {

    private ProductMapper() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    // Convert ProductEntity to Product
    public static Product toDomainFromEntity(ProductEntity entity) {
        return Product.builder()
                .id(entity.getId())
                .code(entity.getCode())
                .name(entity.getName())
                .description(entity.getDescription())
                .category(entity.getCategory())
                .price(entity.getPrice())
                .inventories(entity.getInventories() != null
                        ? entity.getInventories().stream()
                        .map(InventoryMapper::toDomainFromEntity)
                        .collect(Collectors.toList())
                        : null)
                .build();
    }

    // Convert Product to ProductEntity
    public static ProductEntity toEntityFromDomain(Product product) {
        ProductEntity productEntity = ProductEntity.builder()
                .id(product.getId())
                .code(product.getCode())
                .name(product.getName())
                .description(product.getDescription())
                .category(product.getCategory())
                .price(product.getPrice())
                .build();

        // Avoid cyclic dependencies; don't map inventories back to ProductEntity
        return productEntity;
    }

    // Convert ProductDTO to Product
    public static Product toDomainFromDto(ProductDto dto) {
        return Product.builder()
                .id(dto.getId())
                .code(dto.getCode())
                .name(dto.getName())
                .description(dto.getDescription())
                .category(dto.getCategory())
                .price(dto.getPrice())
                .inventories(dto.getInventories() != null
                        ? dto.getInventories().stream()
                        .map(InventoryMapper::toDomainFromDto)
                        .collect(Collectors.toList())
                        : null)
                .build();
    }

    // Convert Product to ProductDTO
    public static ProductDto toDtoFromDomain(Product product) {
        return new ProductDto(
                product.getId(),
                product.getCode(),
                product.getName(),
                product.getPrice(),
                product.getDescription(),
                product.getCategory(),
                product.getInventories() != null
                        ? product.getInventories().stream()
                        .map(InventoryMapper::toDtoFromDomain)
                        .collect(Collectors.toList())
                        : null
        );
    }
}