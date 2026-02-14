package com.example.demo.services;

import com.example.demo.product.Product;
import com.example.demo.model.ProductCategory;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final HashMap<Long, Product> productMap = new HashMap<>();

    // CREATE
    public void createProduct(Product product) {
        if (product.getPrice() < 0) {
            throw new IllegalArgumentException("Price cannot be negative!");
        }
        productMap.put(product.getId(), product);
    }

    // READ (by ID)
    public Product getProductById(Long id) {
        return productMap.get(id);
    }

    // READ ALL
    public List<Product> getAllProducts() {
        return new ArrayList<>(productMap.values());
    }

    // FIND BY CATEGORY
    public List<Product> getProductsByCategory(ProductCategory category) {
        return productMap.values().stream()
                .filter(p -> p.getCategory() == category)
                .collect(Collectors.toList());
    }

    // SEARCH BY NAME
    public List<Product> searchProductsByName(String keyword) {
        return productMap.values().stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    // APPLY DISCOUNT
    public Double applyDiscount(Long id, double percentage) {
        Product product = productMap.get(id);
        if (product == null) return null;

        double discountedPrice = product.getPrice() - (product.getPrice() * (percentage / 100));
        return Math.round(discountedPrice * 100.0) / 100.0; // round to 2 decimal places
    }

    // UPDATE
    public void updateProduct(Long id, Product product) {
        if (product.getPrice() < 0) {
            throw new IllegalArgumentException("Price cannot be negative!");
        }
        productMap.put(id, product);
    }

    // DELETE
    public void deleteProduct(Long id) {
        productMap.remove(id);
    }
}
