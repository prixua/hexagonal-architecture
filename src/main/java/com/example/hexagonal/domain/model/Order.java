package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Domain Entity - Order
 * This is part of the core domain layer and has no dependencies on frameworks
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private String id;
    private String orderNum;
    private BigDecimal value;
    private LocalDateTime createdAt;
    private OrderStatus status;

    public static Order create(String orderNum, BigDecimal value) {
        return Order.builder()
                .orderNum(orderNum)
                .value(value)
                .createdAt(LocalDateTime.now())
                .status(OrderStatus.CREATED)
                .build();
    }
}
