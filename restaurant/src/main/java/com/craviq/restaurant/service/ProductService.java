package com.craviq.restaurant.service;

import com.craviq.restaurant.entity.Product;
import com.craviq.restaurant.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor-based dependency injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Add a new product
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Retrieve all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Retrieve a specific product using its ID
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found with ID: " + id));
    }

    // Update an existing product using its ID
    public Product updateProduct(Long id, Product updatedProduct) {

        // Retrieve the existing product from the database
        Product existingProduct = getProductById(id);

        // Update the product details
        existingProduct.setName(updatedProduct.getName());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setCategory(updatedProduct.getCategory());
        existingProduct.setSize(updatedProduct.getSize());

        // Update the product prices
        existingProduct.setSellingPrice(updatedProduct.getSellingPrice());
        existingProduct.setCostPrice(updatedProduct.getCostPrice());

        // Update product availability
        existingProduct.setAvailable(updatedProduct.isAvailable());

        // Save the updated product in MySQL
        return productRepository.save(existingProduct);
    }

    // Delete an existing product using its ID
    public void deleteProduct(Long id) {

        // Check whether the product exists
        Product existingProduct = getProductById(id);

        // Delete the product from MySQL
        productRepository.delete(existingProduct);
    }

    // Update the availability of an existing product
    public Product updateProductAvailability(Long id, boolean available) {

        // Retrieve the product or throw a 404 exception
        Product existingProduct = getProductById(id);

        // Update only the availability field
        existingProduct.setAvailable(available);

        // Save the updated product in MySQL
        return productRepository.save(existingProduct);
    }

    // Insert multiple products into the database
    public List<Product> addProducts(List<Product> products) {

        // Reject an empty product list
        if (products == null || products.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product list cannot be empty");
        }

        // Save all products using Spring Data JPA
        return productRepository.saveAll(products);
    }
}