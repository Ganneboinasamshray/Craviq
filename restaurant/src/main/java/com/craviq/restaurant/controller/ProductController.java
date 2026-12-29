package com.craviq.restaurant.controller;

import com.craviq.restaurant.entity.Product;
import com.craviq.restaurant.service.ProductService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    // Constructor-based dependency injection
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // API to add a new product
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProduct(@Valid @RequestBody Product product) {
        return productService.addProduct(product);
    }

    // API to retrieve all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // API to retrieve a product by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // API to update an existing product
    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody Product product) {

        return productService.updateProduct(id, product);
    }

    // API to delete a product by ID
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) {

        // Call the service layer to delete the product
        productService.deleteProduct(id);
    }

    // API to update product availability
    @PatchMapping("/{id}/availability")
    public Product updateProductAvailability(
            @PathVariable Long id,
            @RequestParam boolean available) {

        // Call the service layer to update availability
        return productService.updateProductAvailability(id, available);
    }

    // API to insert multiple products at once
    @PostMapping("/bulk")
    @ResponseStatus(HttpStatus.CREATED)
    public List<Product> addProducts(
            @Valid @RequestBody List<@Valid Product> products) {

        // Pass the list of products to the service layer
        return productService.addProducts(products);
    }
}