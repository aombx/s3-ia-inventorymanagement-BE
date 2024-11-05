//package nl.fontys.s3.s3iainventorymanagement.presistance.impl;
//
//import nl.fontys.s3.s3iainventorymanagement.domain.Product;
//import nl.fontys.s3.s3iainventorymanagement.presistance.ProductRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public class FakeProductRepository implements ProductRepository {
//
//    private final List<Product> products = new ArrayList<>();
//
//    @Override
//    public Product save(Product product) {
//        products.add(product);
//        return product;
//    }
//    @Override
//    public boolean existsByCode(String code) {
//        return products.stream().anyMatch(product -> product.getCode().equals(code));
//    }
//    @Override
//    public Optional<Product> findByCode(String code) {
//        return products.stream()
//                .filter(product -> product.getCode().equals(code))
//                .findFirst();
//    }
//
//    @Override
//    public List<Product> findAll() {
//        return new ArrayList<>(products); // Return a copy of the list
//    }
//
//    @Override
//    public boolean deleteByCode(String code) {
//        return products.removeIf(product -> product.getCode().equals(code));
//    }
//
//    @Override
//    public Product update(Product updatedProduct) {
//        deleteByCode(updatedProduct.getCode()); // Remove the old product
//        products.add(updatedProduct); // Add the updated product
//        return updatedProduct;
//    }
//}
