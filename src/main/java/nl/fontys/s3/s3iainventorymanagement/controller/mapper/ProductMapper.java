package nl.fontys.s3.s3iainventorymanagement.controller.mapper;

import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.InventoryDto;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.ProductDto;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.InventoryEntity;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.ProductEntity;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.InventoryMapper;

import java.util.List;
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
                .inventories(
                        entity.getInventories() != null
                                ? entity.getInventories().stream()
                                .map(InventoryMapper::toDomainFromEntity)
                                .collect(Collectors.toList())
                                : null
                )
                .build();
    }

    // Convert Product to ProductEntity
    public static ProductEntity toEntityFromDomain(Product product) {
        return ProductEntity.builder()
                .id(product.getId())
                .code(product.getCode())
                .name(product.getName())
                .description(product.getDescription())
                .category(product.getCategory())
                .price(product.getPrice())
                .build();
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
                .build();
    }

    // Convert Product to ProductDTO
    public static ProductDto toDtoFromDomain(Product product) {
        return new ProductDto(
                product.getId(),
                product.getCode(),
                product.getName(),
                product.getPrice(),
                product.getCategory(),
                product.getDescription(),
                product.getInventories() != null
                        ? product.getInventories().stream()
                        .map(InventoryMapper::toDtoFromDomain)
                        .collect(Collectors.toList())
                        : null
        );
    }
}
