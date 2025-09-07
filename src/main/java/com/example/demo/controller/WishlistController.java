package com.example.demo.controller;

import com.example.demo.entity.Wishlist;
import com.example.demo.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@CrossOrigin(origins = "*")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    @PostMapping("/add")
    public Wishlist addToWishlist(@RequestParam Long userId, @RequestParam Long petId) {
        return wishlistService.addToWishlist(userId, petId);
    }

    @GetMapping("/{userId}")
    public List<Wishlist> getWishlist(@PathVariable Long userId) {
        return wishlistService.getWishlistByUser(userId);
    }

    @DeleteMapping("/remove")
    public String removeFromWishlist(@RequestParam Long userId, @RequestParam Long petId) {
        wishlistService.removeFromWishlist(userId, petId);
        return "Pet removed from wishlist!";
    }
}
