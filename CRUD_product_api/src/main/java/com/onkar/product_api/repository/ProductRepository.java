package com.onkar.product_api.repository;
import com.onkar.product_api.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// JpaRepository<EntityType, PrimaryKeyType> gives all CRUD methods for free!
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Derived Query Method: Spring automatically builds the SQL from this method name
    List<Product> findByCategoryIgnoreCase(String category);
}
