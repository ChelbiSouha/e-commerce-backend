package com.example.e_commerce.DTO;

import com.example.e_commerce.model.OrderItem;
import lombok.Data;
import java.util.List;

@Data
public class CreateOrderRequest {

    private String userId;

    private List<OrderItem> items;

    private double total;
}