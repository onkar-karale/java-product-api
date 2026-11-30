package com.onkar.product_api.service;

import com.onkar.product_api.dto.ProductRequest;
import com.onkar.product_api.dto.ProductResponse;
import com.onkar.product_api.entity.Product;
import com.onkar.product_api.exception.ResourceNotFoundException;
import com.onkar.product_api.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor Injection: Spring automatically wires ProductRepository here
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // CREATE
    public ProductResponse createProduct(ProductRequest request) {
        Product product = new Product(
                request.name(),
                request.category(),
                request.price(),
                request.stock()
        );
        Product savedProduct = productRepository.save(product); // Runs SQL INSERT
        return ProductResponse.from(savedProduct);
    }

    // READ ALL (with optional category filter)
    public List<ProductResponse> getAllProducts(String category) {
        List<Product> products = (category != null && !category.isBlank())
                ? productRepository.findByCategoryIgnoreCase(category)
                : productRepository.findAll(); // Runs SQL SELECT *

        return products.stream()
                .map(ProductResponse::from)
                .toList();
    }

    // READ ONE BY ID
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return ProductResponse.from(product);
    }

    // UPDATE
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        existing.setName(request.name());
        existing.setCategory(request.category());
        existing.setPrice(request.price());
        existing.setStock(request.stock());

        Product updated = productRepository.save(existing); // Runs SQL UPDATE because 'id' already exists
        return ProductResponse.from(updated);
    }

    // DELETE
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id); // Runs SQL DELETE
    }
}
