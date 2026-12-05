package com.company.ordermanagementsystem.order;

import java.util.UUID;

public record OrderRequest(
        UUID orderId,
        String orderName,
        String description,
        Integer price,
        Integer quantity
) {
}
