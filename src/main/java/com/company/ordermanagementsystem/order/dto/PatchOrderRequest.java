package com.company.ordermanagementsystem.order.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record PatchOrderRequest(
        String orderName,
        String description,
        BigDecimal price,
        Integer quantity
) {
}