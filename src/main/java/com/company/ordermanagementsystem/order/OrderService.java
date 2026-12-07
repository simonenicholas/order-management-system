package com.company.ordermanagementsystem.order;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {
        OrderEntity entity = new OrderEntity();
        entity.setId(request.orderId());
        entity.setName(request.orderName());
        entity.setDescription(request.description());
        entity.setPrice(request.price());
        entity.setQuantity(request.quantity());

        OrderEntity saved = orderRepository.save(entity);

        return new OrderResponse(
                saved.getId(), saved.getName(), saved.getDescription(), saved.getPrice(), saved.getQuantity()
        );
    }

    @Transactional(readOnly = true)
    public Page<OrderResponse> getAllOrders(Pageable pageable) {
        return orderRepository.findAll(pageable)
                .map(e -> new OrderResponse(
                        e.getId(), e.getName(), e.getDescription(), e.getPrice(), e.getQuantity()
                ));
    }

    @Transactional
    public OrderResponse updateOrderById(UUID id, OrderRequest request) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));

        order.setName(request.orderName());
        order.setDescription(request.description());
        order.setPrice(request.price());
        order.setQuantity(request.quantity());

        return OrderResponse.from(order);
    }

    @Transactional
    public void deleteOrderById(UUID id) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));

        orderRepository.delete(order);
    }
}
