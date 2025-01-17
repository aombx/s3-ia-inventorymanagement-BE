package nl.fontys.s3.s3iainventorymanagement.controller;

import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.ProductService;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.ProductMapper;
import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.ProductDto;
import nl.fontys.s3.s3iainventorymanagement.domain.dtos.ProductQuantityDTO;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {
    private final ProductService service;

    @PreAuthorize("hasRole('STOCK_MANAGER') or hasRole('PRODUCT_MANAGER') or hasRole('ADMIN')")
    @GetMapping("{code}")
    public ResponseEntity<ProductDto> getProduct(@PathVariable(value = "code") String code) {
        Product product = service.getProduct(code);

        ProductDto productDto = ProductMapper.toDtoFromDomain(product);

        return ResponseEntity.ok(productDto);
    }

    @PreAuthorize("hasRole('STOCK_MANAGER') or hasRole('PRODUCT_MANAGER') or hasRole('ADMIN')")
    @GetMapping()
    public ResponseEntity<List<ProductDto>> getProducts() {
        List<Product> products = service.getProducts();  // Retrieve all products from the service layer
        List<ProductDto> productDtos = products.stream()
                .map(ProductMapper::toDtoFromDomain)
                .toList();
        return ResponseEntity.ok(productDtos);
    }

    @PreAuthorize("hasRole('PRODUCT_MANAGER') or hasRole('ADMIN')")
    @PostMapping()
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto) {
        Product product = ProductMapper.toDomainFromDto(productDto);
        product = service.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(ProductMapper.toDtoFromDomain(product));
    }

    @PreAuthorize("hasRole('PRODUCT_MANAGER') or hasRole('ADMIN')")
    @DeleteMapping("{code}")
    public ResponseEntity<ProductDto> deleteProduct(@PathVariable(value = "code") String code) {
        service.deleteProduct(code);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('PRODUCT_MANAGER') or hasRole('ADMIN')")
    @PutMapping("/{code}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable String code, @RequestBody ProductDto productDto) {
        Product product = ProductMapper.toDomainFromDto(productDto);
        product.setCode(code);

        Product updatedProduct = service.updateProduct(product);
        return ResponseEntity.ok(ProductMapper.toDtoFromDomain(updatedProduct));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ProductDto>> searchProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String code,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Product> productPage = service.searchProducts(name, code, minPrice, maxPrice, page, size);
        Page<ProductDto> productDtoPage = productPage.map(ProductMapper::toDtoFromDomain);
        return ResponseEntity.ok(productDtoPage);
    }
    @PreAuthorize("hasRole('STOCK_MANAGER') or hasRole('PRODUCT_MANAGER') or hasRole('ADMIN')")
    @GetMapping("/{code}/quantity")
    public ResponseEntity<ProductQuantityDTO> getTotalQuantity(@PathVariable String code) {
        ProductQuantityDTO totalQuantity = service.getTotalQuantity(code);
        return ResponseEntity.ok(totalQuantity);
    }
}
