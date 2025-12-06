package com.example.e_commerce.DTO;

import lombok.Data;

@Data
public class AddToCartRequest {
    private String productId;
    private String productName;
    private double price;
    private int quantity;
}
