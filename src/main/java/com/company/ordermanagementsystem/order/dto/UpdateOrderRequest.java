package com.company.ordermanagementsystem.order.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record UpdateOrderRequest(
        @NotNull(message = "Order ID is mandatory!")
        UUID orderId,

        @NotBlank(message = "Order name is mandatory!")
        String orderName,

        @NotBlank(message = "Order description is mandatory!")
        String description,

        @NotNull(message = "Order price is mandatory!")
        BigDecimal price,

        @NotNull(message = "Order quantity is mandatory!")
        Integer quantity
) {
}