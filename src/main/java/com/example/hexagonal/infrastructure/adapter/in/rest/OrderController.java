package com.example.hexagonal.infrastructure.adapter.in.rest;

import com.example.hexagonal.application.port.in.CreateOrderCommand;
import com.example.hexagonal.application.port.in.CreateOrderUseCase;
import com.example.hexagonal.domain.model.Order;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller - Input Adapter
 * Receives HTTP requests and delegates to use cases
 */
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    
    private final CreateOrderUseCase createOrderUseCase;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest request) {
        CreateOrderCommand command = CreateOrderCommand.builder()
                .orderNum(request.getOrderNum())
                .value(request.getValue())
                .build();
        
        Order order = createOrderUseCase.createOrder(command);
        
        OrderResponse response = OrderResponse.fromDomain(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
