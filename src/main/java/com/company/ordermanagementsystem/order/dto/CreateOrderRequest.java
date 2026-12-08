package com.company.ordermanagementsystem.order.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateOrderRequest(
        @NotBlank(message = "Name is mandatory!")
        String orderName,

        @NotBlank(message = "Name is mandatory!")
        String description,

        @NotNull(message = "Price is mandatory!")
        @DecimalMin("0.01")
        @DecimalMax("9999.99")
        BigDecimal price,

        @NotNull(message = "Quantity is mandatory!")
        @Min(1)
        @Max(99)
        Integer quantity
) {
}