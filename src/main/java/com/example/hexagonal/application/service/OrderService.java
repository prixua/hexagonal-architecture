package com.example.hexagonal.application.service;

import com.example.hexagonal.application.port.in.CreateOrderCommand;
import com.example.hexagonal.application.port.in.CreateOrderUseCase;
import com.example.hexagonal.application.port.out.OrderRepositoryPort;
import com.example.hexagonal.domain.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Application Service - Use Case Implementation
 * Contains the business logic for order creation
 */
@Service
@RequiredArgsConstructor
public class OrderService implements CreateOrderUseCase {
    
    private final OrderRepositoryPort orderRepositoryPort;

    @Override
    public Order createOrder(CreateOrderCommand command) {
        // Business logic: Create domain object
        Order order = Order.create(command.getOrderNum(), command.getValue());
        
        // Persist through output port
        return orderRepositoryPort.save(order);
    }
}
