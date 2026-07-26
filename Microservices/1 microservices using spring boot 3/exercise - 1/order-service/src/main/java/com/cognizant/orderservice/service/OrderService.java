package com.cognizant.orderservice.service;

import com.cognizant.orderservice.client.UserClient;
import com.cognizant.orderservice.dto.User;
import com.cognizant.orderservice.entity.Order;
import com.cognizant.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final UserClient userClient;

    public OrderService(OrderRepository repository,
                        UserClient userClient) {
        this.repository = repository;
        this.userClient = userClient;
    }

    public Order createOrder(Order order) {

        User user = userClient.getUserById(order.getUserId());

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        return repository.save(order);
    }

    public List<Order> getOrders() {
        return repository.findAll();
    }
}