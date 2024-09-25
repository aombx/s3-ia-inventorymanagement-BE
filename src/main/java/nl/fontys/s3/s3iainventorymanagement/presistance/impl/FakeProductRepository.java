package nl.fontys.s3.s3iainventorymanagement.presistance.impl;

import nl.fontys.s3.s3iainventorymanagement.business.domain.ProductDomain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FakeProductRepository {

    private final List<ProductDomain> products = new ArrayList<>();

    // Add a product to the fake repository
    public ProductDomain save(ProductDomain product) {
        products.add(product);
        return product;
    }

    // Find a product by code
    public Optional<ProductDomain> findByCode(String code) {
        return products.stream()
                .filter(product -> product.getCode().equals(code))
                .findFirst();
    }

    // Get all products
    public List<ProductDomain> findAll() {
        return new ArrayList<>(products); // Return a copy of the list
    }

    // Delete a product by code
    public boolean deleteByCode(String code) {
        return products.removeIf(product -> product.getCode().equals(code));
    }

    // Update a product by replacing the one with the same code
    public ProductDomain update(ProductDomain updatedProduct) {
        deleteByCode(updatedProduct.getCode()); // Remove the old product
        products.add(updatedProduct); // Add the updated product
        return updatedProduct;
    }
}
