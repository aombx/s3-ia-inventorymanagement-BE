package nl.fontys.s3.s3iainventorymanagement.controller;


import jakarta.annotation.security.RolesAllowed;
import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.ProductService;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.ProductMapper;
import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.ProductDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
@RolesAllowed({"PRODUCT_MANAGER", "ADMIN"})
public class ProductController {
    private final ProductService service;

    @GetMapping("{code}")
    public ResponseEntity<ProductDto> getProduct(@PathVariable(value = "code") String code) {
        Product product = service.getProduct(code);

        ProductDto productDto = ProductMapper.toDtoFromDomain(product);

        return ResponseEntity.ok(productDto);
    }
    @GetMapping()
    public ResponseEntity<List<ProductDto>> getProducts() {
        List<Product> products = service.getProducts();  // Retrieve all products from the service layer
        List<ProductDto> productDtos = products.stream()
                .map(ProductMapper::toDtoFromDomain)
                .toList();  // Convert to DTOs
        return ResponseEntity.ok(productDtos);
    }

    @PostMapping()
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto) {
        Product product = ProductMapper.toDomainFromDto(productDto);
        product = service.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(ProductMapper.toDtoFromDomain(product));
    }
    @DeleteMapping("{code}")
    public ResponseEntity<ProductDto> deleteProduct(@PathVariable(value = "code") String code) {
        service.deleteProduct(code);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{code}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable String code, @RequestBody ProductDto productDto) {
        Product product = ProductMapper.toDomainFromDto(productDto);
        product.setCode(code);

        Product updatedProduct = service.updateProduct(product);
        return ResponseEntity.ok(ProductMapper.toDtoFromDomain(updatedProduct));
    }

}

