package com.example.e_commerce.service;

import com.example.e_commerce.DTO.CreateOrderRequest;
import com.example.e_commerce.model.Order;
import com.example.e_commerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Order createOrder(CreateOrderRequest request) {

        Order order = new Order();
        order.setUserId(request.getUserId());
        order.setItems(request.getItems());
        order.setTotal(request.getTotal());
        order.setStatus("PENDING");

        return orderRepository.save(order);
    }

    public List<Order> getOrdersForUser(String userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId).orElse(null);
    }

    public Order updateOrderStatus(String orderId, String status) {

        Order order = orderRepository.findById(orderId).orElseThrow(
                () -> new RuntimeException("Order not found")
        );

        order.setStatus(status);
        return orderRepository.save(order);
    }
}

