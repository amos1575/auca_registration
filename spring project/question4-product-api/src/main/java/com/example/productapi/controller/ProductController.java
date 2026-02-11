package com.example.productapi.controller;

import com.example.productapi.model.Product;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private List<Product> products = new ArrayList<>();

    public ProductController() {
        // Sample products (10 products with different categories, brands, and prices)
        products.add(new Product(1L, "Laptop Pro", "High performance laptop", 1299.99, "Electronics", 15, "Dell"));
        products.add(new Product(2L, "iPhone 13", "Latest smartphone", 999.99, "Electronics", 25, "Apple"));
        products.add(new Product(3L, "Samsung TV", "4K Smart TV", 799.99, "Electronics", 10, "Samsung"));
        products.add(new Product(4L, "Running Shoes", "Comfortable running shoes", 89.99, "Sports", 50, "Nike"));
        products.add(new Product(5L, "Yoga Mat", "Non-slip yoga mat", 29.99, "Sports", 100, "Adidas"));
        products.add(new Product(6L, "Coffee Maker", "Automatic coffee maker", 79.99, "Home", 20, "Philips"));
        products.add(new Product(7L, "Blender", "High speed blender", 149.99, "Home", 12, "Vitamix"));
        products.add(new Product(8L, "Desk Lamp", "LED desk lamp", 39.99, "Home", 0, "IKEA"));
        products.add(new Product(9L, "Wireless Mouse", "Bluetooth wireless mouse", 29.99, "Electronics", 45, "Logitech"));
        products.add(new Product(10L, "Backpack", "Travel backpack", 59.99, "Sports", 30, "North Face"));
    }

    @GetMapping
    public List<Product> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {
        int start = page * limit;
        int end = Math.min(start + limit, products.size());
        return products.subList(start, end);
    }

    @GetMapping("/{productId}")
    public Product getProductById(@PathVariable Long productId) {
        return products.stream().filter(p -> p.getProductId().equals(productId)).findFirst().orElse(null);
    }

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return products.stream().filter(p -> p.getCategory().equalsIgnoreCase(category)).toList();
    }

    @GetMapping("/brand/{brand}")
    public List<Product> getProductsByBrand(@PathVariable String brand) {
        return products.stream().filter(p -> p.getBrand().equalsIgnoreCase(brand)).toList();
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(lowerKeyword) || 
                             p.getDescription().toLowerCase().contains(lowerKeyword))
                .toList();
    }

    @GetMapping("/price-range")
    public List<Product> getProductsByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        return products.stream().filter(p -> p.getPrice() >= min && p.getPrice() <= max).toList();
    }

    @GetMapping("/in-stock")
    public List<Product> getInStockProducts() {
        return products.stream().filter(p -> p.getStockQuantity() > 0).toList();
    }

    @PostMapping
    public void addProduct(@RequestBody Product product) {
        products.add(product);
    }

    @PutMapping("/{productId}")
    public void updateProduct(@PathVariable Long productId, @RequestBody Product updatedProduct) {
        products.replaceAll(p -> p.getProductId().equals(productId) ? updatedProduct : p);
    }

    @PatchMapping("/{productId}/stock")
    public void updateStock(@PathVariable Long productId, @RequestParam int quantity) {
        products.replaceAll(p -> {
            if (p.getProductId().equals(productId)) {
                p.setStockQuantity(quantity);
            }
            return p;
        });
    }

    @DeleteMapping("/{productId}")
    public void deleteProduct(@PathVariable Long productId) {
        products.removeIf(p -> p.getProductId().equals(productId));
    }
}