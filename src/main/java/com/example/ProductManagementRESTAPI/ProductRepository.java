package com.example.ProductManagementRESTAPI;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Find by category (findByCategoryIgnoreCase)
    List<Product> findByCategoryIgnoreCase(String category);

    // Find by product name (findByProductNameIgnoreCase)
    List<Product> findByProductNameIgnoreCase(String productName);

    // Custom method to support deletion by product name
    void deleteByProductNameIgnoreCase(String productName);
}