package com.company.ordermanagementsystem.order;

import java.util.UUID;

public record OrderResponse(
        UUID orderId,
        String orderName,
        String description,
        Integer price,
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
