package com.example.e_commerce.service;


import com.example.e_commerce.DTO.AddToCartRequest;
import com.example.e_commerce.DTO.UpdateCartRequest;
import com.example.e_commerce.model.Cart;
import com.example.e_commerce.model.CartItem;
import com.example.e_commerce.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;

    public Cart getCart(String userId) {
        return cartRepository.findByUserId(userId)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUserId(userId);
                    return cartRepository.save(newCart);
                });
    }

    public Cart addToCart(String userId, AddToCartRequest request) {

        Cart cart = getCart(userId);

        CartItem existing = cart.getItems().stream()
                .filter(it -> it.getProductId().equals(request.getProductId()))
                .findFirst()
                .orElse(null);

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + request.getQuantity());
        } else {
            cart.getItems().add(new CartItem(
                    request.getProductId(),
                    request.getProductName(),
                    request.getPrice(),
                    request.getQuantity()
            ));
        }

        cart.calculateTotal();
        return cartRepository.save(cart);
    }

    public Cart updateItem(String userId, String productId, UpdateCartRequest request) {

        Cart cart = getCart(userId);

        cart.getItems().forEach(item -> {
            if (item.getProductId().equals(productId)) {
                item.setQuantity(request.getQuantity());
            }
        });

        cart.calculateTotal();
        return cartRepository.save(cart);
    }

    public Cart removeItem(String userId, String productId) {

        Cart cart = getCart(userId);
        cart.getItems().removeIf(item -> item.getProductId().equals(productId));

        cart.calculateTotal();
        return cartRepository.save(cart);
    }

    public void clearCart(String userId) {
        Cart cart = getCart(userId);
        cart.getItems().clear();
        cart.calculateTotal();
        cartRepository.save(cart);
    }
}

