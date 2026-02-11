package com.example.userprofileapi.controller;

import com.example.userprofileapi.model.UserProfile;
import com.example.userprofileapi.model.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {
    private List<UserProfile> users = new ArrayList<>();

    public UserProfileController() {
        users.add(new UserProfile(1L, "john_doe", "john@example.com", "John Doe", 28, "USA", "Software developer", true));
        users.add(new UserProfile(2L, "jane_smith", "jane@example.com", "Jane Smith", 25, "UK", "Designer", true));
        users.add(new UserProfile(3L, "alice_johnson", "alice@example.com", "Alice Johnson", 30, "Canada", "Product Manager", false));
    }

    @GetMapping
    public ApiResponse<List<UserProfile>> getAllUsers() {
        return new ApiResponse<>(true, "Users retrieved successfully", users);
    }

    @GetMapping("/{userId}")
    public ApiResponse<UserProfile> getUserById(@PathVariable Long userId) {
        UserProfile user = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst().orElse(null);
        if (user != null) {
            return new ApiResponse<>(true, "User found", user);
        }
        return new ApiResponse<>(false, "User not found", null);
    }

    @GetMapping("/username/{username}")
    public ApiResponse<UserProfile> getUserByUsername(@PathVariable String username) {
        UserProfile user = users.stream().filter(u -> u.getUsername().equalsIgnoreCase(username)).findFirst().orElse(null);
        if (user != null) {
            return new ApiResponse<>(true, "User found", user);
        }
        return new ApiResponse<>(false, "User not found", null);
    }

    @GetMapping("/country/{country}")
    public ApiResponse<List<UserProfile>> getUsersByCountry(@PathVariable String country) {
        List<UserProfile> result = users.stream().filter(u -> u.getCountry().equalsIgnoreCase(country)).toList();
        return new ApiResponse<>(true, "Users filtered by country", result);
    }

    @GetMapping("/age-range")
    public ApiResponse<List<UserProfile>> getUsersByAgeRange(@RequestParam int minAge, @RequestParam int maxAge) {
        List<UserProfile> result = users.stream().filter(u -> u.getAge() >= minAge && u.getAge() <= maxAge).toList();
        return new ApiResponse<>(true, "Users filtered by age range", result);
    }

    @PostMapping
    public ApiResponse<UserProfile> createUser(@RequestBody UserProfile userProfile) {
        users.add(userProfile);
        return new ApiResponse<>(true, "User profile created successfully", userProfile);
    }

    @PutMapping("/{userId}")
    public ApiResponse<UserProfile> updateUser(@PathVariable Long userId, @RequestBody UserProfile updatedProfile) {
        UserProfile existing = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst().orElse(null);
        if (existing != null) {
            users.replaceAll(u -> u.getUserId().equals(userId) ? updatedProfile : u);
            return new ApiResponse<>(true, "User profile updated successfully", updatedProfile);
        }
        return new ApiResponse<>(false, "User not found", null);
    }

    @PatchMapping("/{userId}/activate")
    public ApiResponse<UserProfile> activateUser(@PathVariable Long userId) {
        UserProfile user = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst().orElse(null);
        if (user != null) {
            user.setActive(true);
            return new ApiResponse<>(true, "User activated successfully", user);
        }
        return new ApiResponse<>(false, "User not found", null);
    }

    @PatchMapping("/{userId}/deactivate")
    public ApiResponse<UserProfile> deactivateUser(@PathVariable Long userId) {
        UserProfile user = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst().orElse(null);
        if (user != null) {
            user.setActive(false);
            return new ApiResponse<>(true, "User deactivated successfully", user);
        }
        return new ApiResponse<>(false, "User not found", null);
    }

    @DeleteMapping("/{userId}")
    public ApiResponse<Void> deleteUser(@PathVariable Long userId) {
        users.removeIf(u -> u.getUserId().equals(userId));
        return new ApiResponse<>(true, "User deleted successfully", null);
    }
}