package nl.fontys.s3.s3iainventorymanagement.controller.mapper;

import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.InventoryDto;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.InventoryEntity;

public class InventoryMapper {

    // Convert InventoryEntity to Inventory
    public static Inventory toDomainFromEntity(InventoryEntity entity) {
        return Inventory.builder()
                .id(entity.getId())
                .productCode(entity.getProductCode())
                .quantity(entity.getQuantity())
                .location(entity.getLocation())
                .lastRestockedDate(entity.getLastRestockedDate())
                .build();
    }

    // Convert Inventory to InventoryEntity
    public static InventoryEntity toEntityFromDomain(Inventory inventory) {
        return InventoryEntity.builder()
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

    // Convert Inventory to InventoryDto
    public static InventoryDto toDtoFromDomain(Inventory inventory) {
        return new InventoryDto(
                inventory.getId(),
                inventory.getProductCode(),
                inventory.getQuantity(),
                inventory.getLocation(),
                inventory.getLastRestockedDate()
        );
    }
}
