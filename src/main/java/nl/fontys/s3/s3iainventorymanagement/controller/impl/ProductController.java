package nl.fontys.s3.s3iainventorymanagement.controller.impl;


import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.ProductService;
import nl.fontys.s3.s3iainventorymanagement.business.domain.ProductDomain;
import nl.fontys.s3.s3iainventorymanagement.business.mapper.ProductConvertor;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.ProductDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {
    private final ProductService service;
    @GetMapping("hello")
    public ResponseEntity<String> hello(){
        return ResponseEntity.ok("Hello World");
    }

    @GetMapping("{code}")
    public ResponseEntity<ProductDto> getProduct(@PathVariable(value = "code") String code) {
        ProductDomain ProductDomain = service.getProduct(code);

        ProductDto productDto = ProductConvertor.toControllerDto(ProductDomain);

        return ResponseEntity.ok(productDto);
    }
    @PostMapping()
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto) {
        ProductDomain ProductDomain = ProductConvertor.toBusinessDto(productDto);
        ProductDomain = service.createProduct(ProductDomain);
        return ResponseEntity.status(HttpStatus.CREATED).body(ProductConvertor.toControllerDto(ProductDomain));
    }
    @DeleteMapping("{code}")
    public ResponseEntity<ProductDto> deleteProduct(@PathVariable(value = "code") String code) {
        service.deleteProduct(code);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("{code}")
    public ResponseEntity<ProductDto> updateProduct(@RequestBody ProductDto productDto) {
        ProductDomain ProductDomain = ProductConvertor.toBusinessDto(productDto);
        ProductDomain = service.updateProduct(ProductDomain);
        return ResponseEntity.ok(ProductConvertor.toControllerDto(ProductDomain));
    }
}

