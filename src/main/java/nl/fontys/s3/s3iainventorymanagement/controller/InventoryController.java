package nl.fontys.s3.s3iainventorymanagement.controller;

import jakarta.annotation.security.RolesAllowed;
import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.InventoryService;
import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.InventoryDto;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.InventoryMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/inventory")
@AllArgsConstructor
 public class InventoryController {

    private final InventoryService inventoryService;

    @RolesAllowed({"PRODUCT_MANAGER","STOCK_MANAGER","ADMIN"})
    @GetMapping("/product/{productCode}")
    public ResponseEntity<List<InventoryDto>> getInventoriesByProductCode(@PathVariable String productCode) {
        List<Inventory> inventories = inventoryService.getInventoriesByProductCode(productCode);
        List<InventoryDto> inventoryDtos = inventories.stream()
                .map(InventoryMapper::toDtoFromDomain)
                .toList();

        return ResponseEntity.ok(inventoryDtos);
    }


    @RolesAllowed({"STOCK_MANAGER","ADMIN"})
    @PostMapping()
    public ResponseEntity<InventoryDto> addInventory(@RequestBody InventoryDto inventoryDto) {
        Inventory inventory = InventoryMapper.toDomainFromDto(inventoryDto);
        inventory = inventoryService.addInventory(inventory);
        return ResponseEntity.status(HttpStatus.CREATED).body(InventoryMapper.toDtoFromDomain(inventory));
    }

    @RolesAllowed({"STOCK_MANAGER","ADMIN"})
    @PutMapping("/{id}")
    public ResponseEntity<InventoryDto> updateInventory(@PathVariable long id, @RequestBody InventoryDto inventoryDto) {
        Inventory inventory = InventoryMapper.toDomainFromDto(inventoryDto);
        inventory = inventoryService.updateInventory(inventory);
        return ResponseEntity.ok(InventoryMapper.toDtoFromDomain(inventory));
    }

    @RolesAllowed({"STOCK_MANAGER","ADMIN"})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable long id) {
        inventoryService.deleteInventory(id);
        return ResponseEntity.noContent().build();
    }

    @RolesAllowed({"STOCK_MANAGER","ADMIN"})
    @DeleteMapping("/product/{productCode}")
    public ResponseEntity<Void> deleteInventoriesByProductCode(@PathVariable String productCode) {
        inventoryService.deleteInventoriesByProductCode(productCode);
        return ResponseEntity.noContent().build();
    }

    @RolesAllowed({"PRODUCT_MANAGER","STOCK_MANAGER","ADMIN"})
    @GetMapping
    public ResponseEntity<List<InventoryDto>> getAllInventory() {
        List<Inventory> inventoryList = inventoryService.getAllInventory();
        List<InventoryDto> inventoryDtos = inventoryList.stream()
                .map(InventoryMapper::toDtoFromDomain)
                .toList();

        return ResponseEntity.ok(inventoryDtos);
    }

    @GetMapping("/product/{productCode}/quantity")
    public ResponseEntity<Integer> getTotalQuantityByProductCode(@PathVariable String productCode) {
        int totalQuantity = inventoryService.getTotalQuantityByProductCode(productCode);
        return ResponseEntity.ok(totalQuantity);
    }

    @RolesAllowed({"PRODUCT_MANAGER","STOCK_MANAGER","ADMIN"})
    @GetMapping("/paginated")
    public ResponseEntity<Page<InventoryDto>> getInventoriesPaginated(
            @RequestParam(value = "productCode", required = false) String productCode,
            @RequestParam(value = "location", required = false) String location,
            @RequestParam(value = "startDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(value = "endDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Inventory> inventoryPage = inventoryService.getInventories(productCode, location, startDate, endDate, pageable);
        Page<InventoryDto> inventoryDtoPage = inventoryPage.map(InventoryMapper::toDtoFromDomain);

        return ResponseEntity.ok(inventoryDtoPage);
    }


}
