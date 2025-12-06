package com.example.ProductManagementRESTAPI;

import java.util.List;

public interface ProductService {

    ProductDTO addProduct(ProductDTO productDTO);

    List<Product> getAllProducts();

    // Renamed for clarity, handles search by category
    List<Product> searchProductsByCategory(String category);

    void deleteProductByName(String name);
}