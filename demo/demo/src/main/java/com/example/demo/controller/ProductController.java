package com.example.demo.controller;
import com.example.demo.product.Product;
import com.example.demo.services.ProductService;
import com.example.demo.model.ProductCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // CREATE (POST)
    @PostMapping("/create")
    public String create(@RequestBody Product product) {
        productService.createProduct(product);
        return "✅ Product successfully created";
    }

    // READ (GET by ID)
    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // READ ALL (GET)
    @GetMapping("/all")
    public List<Product> getAll() {
        return productService.getAllProducts();
    }

    // FIND BY CATEGORY
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable ProductCategory category) {
        return productService.getProductsByCategory(category);
    }

    // SEARCH BY NAME
    @GetMapping("/search/{name}")
    public List<Product> searchByName(@PathVariable String name) {
        return productService.searchProductsByName(name);
    }

    // APPLY DISCOUNT
    @GetMapping("/discount/{id}/{percentage}")
    public String applyDiscount(@PathVariable Long id, @PathVariable double percentage) {
        Double discountedPrice = productService.applyDiscount(id, percentage);
        if (discountedPrice == null) return "❌ Product not found!";
        return "💰 Discounted Price = " + discountedPrice;
    }

    // UPDATE (PUT)
    @PutMapping("/update/{id}")
    public String update(@PathVariable Long id, @RequestBody Product product) {
        productService.updateProduct(id, product);
        return "✏️ Product successfully updated";
    }

    // DELETE (DELETE)
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "🗑️ Product successfully deleted";
    }
}
