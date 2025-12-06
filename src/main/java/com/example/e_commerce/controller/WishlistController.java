package com.example.e_commerce.controller;

import com.example.e_commerce.model.Wishlist;
import com.example.e_commerce.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
@CrossOrigin("*")
public class WishlistController {

    private final WishlistService wishlistService;

    @GetMapping("/{userId}")
    public Wishlist getWishlist(@PathVariable String userId) {
        return wishlistService.getWishlist(userId);
    }

    @PostMapping("/{userId}/{productId}")
    public Wishlist addProduct(@PathVariable String userId, @PathVariable String productId) {
        return wishlistService.addProduct(userId, productId);
    }

    @DeleteMapping("/{userId}/{productId}")
    public Wishlist removeProduct(@PathVariable String userId, @PathVariable String productId) {
        return wishlistService.removeProduct(userId, productId);
    }

    @DeleteMapping("/clear/{userId}")
    public void clearWishlist(@PathVariable String userId) {
        wishlistService.clearWishlist(userId);
    }
}
