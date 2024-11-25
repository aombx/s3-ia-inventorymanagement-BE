package nl.fontys.s3.s3iainventorymanagement.controller.mapper;

import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.InventoryDto;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.ProductDto;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.InventoryEntity;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.ProductEntity;

public class InventoryMapper {

    private InventoryMapper() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
        // Convert InventoryEntity to Inventory
        public static Inventory toDomainFromEntity(InventoryEntity entity) {
            return Inventory.builder()
                    .id(entity.getId())
                    .productCode(entity.getProduct().getCode()) // Convert product entity to product code
                    .quantity(entity.getQuantity())
                    .location(entity.getLocation())
                    .lastRestockedDate(entity.getLastRestockedDate())
                    .build();
        }

        // Convert Inventory to InventoryEntity with ProductEntity
        public static InventoryEntity toEntityFromDomain(Inventory inventory, ProductEntity product) {
            return InventoryEntity.builder()
                    .product(product)
                    .quantity(inventory.getQuantity())
                    .location(inventory.getLocation())
                    .lastRestockedDate(inventory.getLastRestockedDate())
                    .build();
        }

        // Convert Inventory to InventoryDto
        public static InventoryDto toDtoFromDomain(Inventory inventory) {
            return InventoryDto.builder()
                    .id(inventory.getId())
                    .productCode(inventory.getProductCode())
                    .quantity(inventory.getQuantity())
                    .location(inventory.getLocation())
                    .lastRestockedDate(inventory.getLastRestockedDate())
                    .build();
        }

        // Convert InventoryDto to Inventory
        public static Inventory toDomainFromDto(InventoryDto dto) {
            return Inventory.builder()
                    .id(dto.getId())
                    .productCode(dto.getProductCode())
                    .quantity(dto.getQuantity())
                    .location(dto.getLocation())
                    .lastRestockedDate(dto.getLastRestockedDate())
                    .build();
        }
    }