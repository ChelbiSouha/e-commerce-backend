package com.example.e_commerce.controller;



import com.example.e_commerce.DTO.AddToCartRequest;
import com.example.e_commerce.DTO.UpdateCartRequest;
import com.example.e_commerce.model.Cart;
import com.example.e_commerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CartController {

    private final CartService cartService;

    @GetMapping("/{userId}")
    public Cart getCart(@PathVariable String userId) {
        return cartService.getCart(userId);
    }

    @PostMapping("/{userId}/add")
    public Cart addToCart(
            @PathVariable String userId,
            @RequestBody AddToCartRequest request
    ) {
        return cartService.addToCart(userId, request);
    }

    @PutMapping("/{userId}/update/{productId}")
    public Cart updateItem(
            @PathVariable String userId,
            @PathVariable String productId,
            @RequestBody UpdateCartRequest request
    ) {
        return cartService.updateItem(userId, productId, request);
    }

    @DeleteMapping("/{userId}/remove/{productId}")
    public Cart removeItem(
            @PathVariable String userId,
            @PathVariable String productId
    ) {
        return cartService.removeItem(userId, productId);
    }

    @DeleteMapping("/{userId}/clear")
    public void clearCart(@PathVariable String userId) {
        cartService.clearCart(userId);
    }
}
