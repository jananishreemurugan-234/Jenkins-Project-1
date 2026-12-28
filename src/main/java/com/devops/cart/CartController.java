package com.devops.cart;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class CartController {

    private static final List<Product> PRODUCTS = List.of(
        new Product(1, "Laptop", "Computers", 64999,
            "15.6-inch FHD display, 16 GB RAM, 512 GB NVMe SSD", "Bestseller", "laptop"),
        new Product(2, "Mechanical Keyboard", "Accessories", 3499,
            "Hot-swappable tactile switches with white backlight", "Popular", "keyboard"),
        new Product(3, "USB-C Hub", "Accessories", 1899,
            "7-in-1 adapter with 4K HDMI, USB 3.0 and 100W PD", "Essential", "hub"),
        new Product(4, "Wireless Mouse", "Accessories", 1299,
            "Ergonomic dual-mode Bluetooth and 2.4 GHz mouse", "Value", "mouse"),
        new Product(5, "27-inch Monitor", "Computers", 15499,
            "IPS QHD anti-glare panel with 100 Hz refresh rate", "Top Rated", "monitor"),
        new Product(6, "Noise-Cancelling Headphones", "Audio", 4999,
            "Over-ear wireless audio with 40-hour battery life", "New", "headphones")
    );

    @GetMapping("/api/status")
    public Map<String, Object> status() {
        return Map.of(
            "app", "Shopping Cart DevOps Demo",
            "status", "UP",
            "version", "1.0.0"
        );
    }

    @GetMapping("/api/items")
    public List<String> getItems() {
        return PRODUCTS.stream()
            .map(Product::name)
            .toList();
    }

    @GetMapping("/api/products")
    public List<Product> getProducts() {
        return PRODUCTS;
    }

    public record Product(
        int id,
        String name,
        String category,
        int price,
        String description,
        String badge,
        String icon
    ) {}
}