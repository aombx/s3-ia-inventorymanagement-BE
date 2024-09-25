package nl.fontys.s3.s3iainventorymanagement.business.mapper;


import nl.fontys.s3.s3iainventorymanagement.business.domain.ProductDomain;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.ProductDto;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.ProductEntity;

public class ProductConvertor {
    // Convert Controller DTO to Business DTO
    public static ProductDomain toBusinessDto(ProductDto controllerDto) {
        return ProductDomain.builder()
                .id(0)
                .code(controllerDto.getCode())
                .name(controllerDto.getName())
                .price(controllerDto.getPrice())
                .quantity(controllerDto.getQuantity())
                .location(null)
                .build();
    }

    // Convert Business DTO to Entity
    public static ProductEntity toEntity(ProductDomain businessDto) {
        return ProductEntity.builder()
                .code(businessDto.getCode())
                .name(businessDto.getName())
                .price(businessDto.getPrice())
                .quantity(businessDto.getQuantity())
                .location(businessDto.getLocation())
                .build();
    }

    // Convert Entity to Business DTO
    public static ProductDomain toBusinessDto(ProductEntity entity) {
        return new ProductDomain(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getPrice(),
                entity.getQuantity(),
                entity.getLocation()
        );
    }

    // Convert Business DTO to Controller DTO
    public static ProductDto toControllerDto(ProductDomain businessDto) {
        return new ProductDto(
                businessDto.getCode(),
                businessDto.getName(),
                businessDto.getPrice(),
                businessDto.getQuantity()
        );
    }
}

