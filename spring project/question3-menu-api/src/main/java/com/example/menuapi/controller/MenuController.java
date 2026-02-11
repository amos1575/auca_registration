package com.example.menuapi.controller;

import com.example.menuapi.model.MenuItem;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    private List<MenuItem> menuItems = new ArrayList<>();

    public MenuController() {
        // Sample menu items (8 different items across all categories)
        menuItems.add(new MenuItem(1L, "Spring Rolls", "Crispy vegetable spring rolls", 5.99, "Appetizer", true));
        menuItems.add(new MenuItem(2L, "Soup", "Hot and sour soup", 4.50, "Appetizer", true));
        menuItems.add(new MenuItem(3L, "Grilled Chicken", "Perfectly grilled chicken breast", 12.99, "Main Course", true));
        menuItems.add(new MenuItem(4L, "Pasta Carbonara", "Classic Italian pasta", 11.99, "Main Course", true));
        menuItems.add(new MenuItem(5L, "Chocolate Cake", "Rich dark chocolate cake", 6.99, "Dessert", true));
        menuItems.add(new MenuItem(6L, "Cheesecake", "Creamy New York cheesecake", 7.50, "Dessert", false));
        menuItems.add(new MenuItem(7L, "Iced Tea", "Fresh brewed iced tea", 2.50, "Beverage", true));
        menuItems.add(new MenuItem(8L, "Coffee", "Freshly brewed espresso coffee", 3.50, "Beverage", true));
    }

    @GetMapping
    public List<MenuItem> getAllMenuItems() {
        return menuItems;
    }

    @GetMapping("/{id}")
    public MenuItem getMenuItemById(@PathVariable Long id) {
        return menuItems.stream().filter(item -> item.getId().equals(id)).findFirst().orElse(null);
    }

    @GetMapping("/category/{category}")
    public List<MenuItem> getItemsByCategory(@PathVariable String category) {
        return menuItems.stream().filter(item -> item.getCategory().equalsIgnoreCase(category)).toList();
    }

    @GetMapping("/available")
    public List<MenuItem> getAvailableItems(@RequestParam(defaultValue = "true") boolean available) {
        return menuItems.stream().filter(item -> item.isAvailable() == available).toList();
    }

    @GetMapping("/search")
    public List<MenuItem> searchByName(@RequestParam String name) {
        return menuItems.stream().filter(item -> item.getName().toLowerCase().contains(name.toLowerCase())).toList();
    }

    @PostMapping
    public void addMenuItem(@RequestBody MenuItem menuItem) {
        menuItems.add(menuItem);
    }

    @PutMapping("/{id}/availability")
    public void toggleAvailability(@PathVariable Long id) {
        menuItems.replaceAll(item -> {
            if (item.getId().equals(id)) {
                item.setAvailable(!item.isAvailable());
            }
            return item;
        });
    }

    @DeleteMapping("/{id}")
    public void deleteMenuItem(@PathVariable Long id) {
        menuItems.removeIf(item -> item.getId().equals(id));
    }
}