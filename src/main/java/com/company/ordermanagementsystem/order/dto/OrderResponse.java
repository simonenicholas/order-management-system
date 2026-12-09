package com.company.ordermanagementsystem.order.dto;

import com.company.ordermanagementsystem.order.OrderEntity;
import com.company.ordermanagementsystem.order.OrderEntity.OrderStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderResponse(
        UUID orderId,
        String orderName,
        String description,
        OrderStatus status,
        BigDecimal price,
        Integer quantity

) {
    public static OrderResponse from(OrderEntity order) {
        return new OrderResponse(
                order.getId(),
                order.getName(),
                order.getDescription(),
                order.getStatus(),
                order.getPrice(),
                order.getQuantity()
        );
    }
}
