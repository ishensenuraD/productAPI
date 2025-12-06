package com.example.ProductManagementRESTAPI;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductDTO {

    // Validation: Product name and category are not empty (@NotBlank)
    @NotBlank(message = "Product name is required.")
    private String productName;

    @NotBlank(message = "Category is required.")
    private String category;

    // Validation: Price and quantity are positive values (@Min(1))
    @Min(value = 1, message = "Price must be at least 1.")
    private double price;

    @Min(value = 1, message = "Quantity must be at least 1.")
    private int quantity;
}