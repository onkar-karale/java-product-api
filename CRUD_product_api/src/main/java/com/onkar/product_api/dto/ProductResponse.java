package com.onkar.product_api.dto;
import com.onkar.product_api.entity.Product;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// Represents the exact JSON returned to Postman / frontend clients
public record ProductResponse(
        Long id,
        String name,
        String category,
        BigDecimal price,
        Integer stock,
        LocalDateTime createdAt
) {
    // Static factory helper: cleanly converts a database Entity into a Response DTO
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getStock(),
                product.getCreatedAt()
        );
    }
}
