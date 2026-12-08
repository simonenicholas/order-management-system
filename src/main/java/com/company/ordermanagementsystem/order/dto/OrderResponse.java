package com.company.ordermanagementsystem.order.dto;

import com.company.ordermanagementsystem.order.OrderEntity;

import java.util.UUID;

public record OrderResponse(
        UUID orderId,
        String orderName,
        String description,
        java.math.BigDecimal price,
        Integer quantity
) {
    public static OrderResponse from(OrderEntity order) {
        return new OrderResponse(
                order.getId(),
                order.getName(),
                order.getDescription(),
                order.getPrice(),
                order.getQuantity()
        );
    }
}
