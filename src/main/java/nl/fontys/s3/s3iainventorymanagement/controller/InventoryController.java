package nl.fontys.s3.s3iainventorymanagement.controller;

import jakarta.annotation.security.RolesAllowed;
import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.InventoryService;
import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.InventoryDto;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.InventoryMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@AllArgsConstructor
@RolesAllowed({"STOCK_MANAGER", "ADMIN"})
public class InventoryController {
    private final InventoryService inventoryService;

    @GetMapping("/product/{productCode}")
    public ResponseEntity<List<InventoryDto>> getInventoriesByProductCode(@PathVariable String productCode) {
        List<Inventory> inventories = inventoryService.getInventoriesByProductCode(productCode);
        List<InventoryDto> inventoryDtos = inventories.stream()
                .map(InventoryMapper::toDtoFromDomain)
                .toList();

        return ResponseEntity.ok(inventoryDtos);
    }



    @PostMapping()
    public ResponseEntity<InventoryDto> addInventory(@RequestBody InventoryDto inventoryDto) {
        Inventory inventory = InventoryMapper.toDomainFromDto(inventoryDto);
        inventory = inventoryService.addInventory(inventory);
        return ResponseEntity.status(HttpStatus.CREATED).body(InventoryMapper.toDtoFromDomain(inventory));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventoryDto> updateInventory(@PathVariable long id, @RequestBody InventoryDto inventoryDto) {
        Inventory inventory = InventoryMapper.toDomainFromDto(inventoryDto);
        inventory = inventoryService.updateInventory(inventory);
        return ResponseEntity.ok(InventoryMapper.toDtoFromDomain(inventory));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable long id) {
        inventoryService.deleteInventory(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/product/{productCode}")
    public ResponseEntity<Void> deleteInventoriesByProductCode(@PathVariable String productCode) {
        inventoryService.deleteInventoriesByProductCode(productCode);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<InventoryDto>> getAllInventory() {
        List<Inventory> inventoryList = inventoryService.getAllInventory();
        List<InventoryDto> inventoryDtos = inventoryList.stream()
                .map(InventoryMapper::toDtoFromDomain)
                .toList();

        return ResponseEntity.ok(inventoryDtos);
    }
}
