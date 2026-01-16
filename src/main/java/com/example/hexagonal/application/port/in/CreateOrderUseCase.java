package com.example.hexagonal.application.port.in;

import com.example.hexagonal.domain.model.Order;

/**
 * Input Port - Use Case Interface
 * Defines the contract for creating orders
 */
public interface CreateOrderUseCase {
    Order createOrder(CreateOrderCommand command);
}
