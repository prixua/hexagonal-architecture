package com.example.hexagonal.infrastructure.adapter.in.rest;

import com.example.hexagonal.domain.model.Order;
import com.example.hexagonal.domain.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * REST Response DTO for order
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private String id;
    private String orderNum;
    private BigDecimal value;
    private LocalDateTime createdAt;
    private OrderStatus status;

    public static OrderResponse fromDomain(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .orderNum(order.getOrderNum())
                .value(order.getValue())
                .createdAt(order.getCreatedAt())
                .status(order.getStatus())
                .build();
    }
}
