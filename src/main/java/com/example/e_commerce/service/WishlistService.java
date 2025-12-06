package com.example.e_commerce.service;

import com.example.e_commerce.model.Wishlist;
import com.example.e_commerce.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WishlistService {

    private final WishlistRepository wishlistRepository;

    public Wishlist getWishlist(String userId) {
        return wishlistRepository.findByUserId(userId)
                .orElse(Wishlist.builder().userId(userId).productIds(new ArrayList<>()).build());
    }

    public Wishlist addProduct(String userId, String productId) {
        Wishlist wishlist = getWishlist(userId);
        if (!wishlist.getProductIds().contains(productId)) {
            wishlist.getProductIds().add(productId);
        }
        return wishlistRepository.save(wishlist);
    }

    public Wishlist removeProduct(String userId, String productId) {
        Wishlist wishlist = getWishlist(userId);
        wishlist.getProductIds().remove(productId);
        return wishlistRepository.save(wishlist);
    }

    public void clearWishlist(String userId) {
        Wishlist wishlist = getWishlist(userId);
        wishlist.getProductIds().clear();
        wishlistRepository.save(wishlist);
    }
}
