package com.craviq.restaurant.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "products")
public class Product {

    // Unique product ID generated automatically by MySQL
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    // Product name is mandatory
    @NotBlank
    @Column(nullable = false)
    private String name;

    // Optional product description
    private String description;

    // Product category
    @NotBlank
    private String category;

    // Default product size is Regular
    @NotBlank
    @Column(nullable = false)
    private String size = "Regular";

    // Selling price is mandatory and cannot be negative
    @NotNull
    @DecimalMin("0.0")
    @Digits(integer = 8, fraction = 2)
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal sellingPrice;

    // Preparation cost can remain unknown until verified
    // Null values are allowed, but negative values are not
    @DecimalMin("0.00")
    @Digits(integer = 8, fraction = 2)
    @Column(nullable = true, precision = 10, scale = 2)
    private BigDecimal costPrice;

    // Products are available by default
    private boolean available = true;

    // Default constructor required by JPA
    public Product() {
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(BigDecimal sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public BigDecimal getCostPrice() {
        return costPrice;
    }

    public void setCostPrice(BigDecimal costPrice) {
        this.costPrice = costPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}