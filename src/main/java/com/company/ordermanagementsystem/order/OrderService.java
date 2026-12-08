package com.company.ordermanagementsystem.order;

import com.company.ordermanagementsystem.exception.ResourceNotFoundException;
import com.company.ordermanagementsystem.order.dto.CreateOrderRequest;
import com.company.ordermanagementsystem.order.dto.OrderResponse;
import com.company.ordermanagementsystem.order.dto.PatchOrderRequest;
import com.company.ordermanagementsystem.order.dto.UpdateOrderRequest;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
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
    public OrderResponse createOrder(CreateOrderRequest request) {
        OrderEntity entity = new OrderEntity();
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
    public OrderResponse updateOrderById(UUID id, @Valid UpdateOrderRequest request) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id" + id));

        order.setName(request.orderName());
        order.setDescription(request.description());
        order.setPrice(request.price());
        order.setQuantity(request.quantity());

        return OrderResponse.from(order);
    }

    @Transactional
    public OrderResponse patchOrderById(UUID id, @Valid PatchOrderRequest request) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id" + id));

        if (request.orderName() != null) order.setName(request.orderName());
        if (request.description() != null) order.setDescription(request.description());
        if (request.price() != null) order.setPrice(request.price());
        if (request.quantity() != null) order.setQuantity(request.quantity());

        return OrderResponse.from(order);
    }

    @Transactional
    public void deleteOrderById(UUID id) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id" + id));

        orderRepository.delete(order);
    }
}
