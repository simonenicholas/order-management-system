package com.company.ordermanagementsystem.order;

import com.company.ordermanagementsystem.exception.BusinessException;
import com.company.ordermanagementsystem.exception.ResourceNotFoundException;
import com.company.ordermanagementsystem.order.dto.CreateOrderRequest;
import com.company.ordermanagementsystem.order.dto.OrderResponse;
import com.company.ordermanagementsystem.order.dto.PatchOrderRequest;
import com.company.ordermanagementsystem.order.dto.UpdateOrderRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    private OrderEntity findOrThrow(UUID id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    private void transitionTo(
            OrderEntity entity,
            OrderEntity.OrderStatus status
    ) {
        OrderEntity.OrderStatus currentStatus = entity.getStatus();

        if (!currentStatus.canTransitionTo(status)) {
            throw new BusinessException(
                    "Cannot change order from " + currentStatus + " to " + status);
        }

        entity.setStatus(status);
    }

    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        OrderEntity entity = new OrderEntity();
        entity.setName(request.orderName());
        entity.setDescription(request.description());
        entity.setStatus(OrderEntity.OrderStatus.PENDING);
        entity.setPrice(request.price());
        entity.setQuantity(request.quantity());

        OrderEntity saved = orderRepository.save(entity);

        return OrderResponse.from(saved);
    }

    @Transactional
    public OrderEntity confirmOrder(UUID id) {
        OrderEntity entity = findOrThrow(id);
        transitionTo(entity, OrderEntity.OrderStatus.CONFIRMED);
        return orderRepository.save(entity);
    }

    @Transactional
    public OrderEntity shipOrder(UUID id) {
        OrderEntity entity = findOrThrow(id);
        transitionTo(entity, OrderEntity.OrderStatus.SHIPPED);
        return orderRepository.save(entity);
    }

    @Transactional
    public OrderEntity deliverOrder(UUID id) {
        OrderEntity entity = findOrThrow(id);
        transitionTo(entity, OrderEntity.OrderStatus.DELIVERED);
        return orderRepository.save(entity);
    }

    @Transactional
    public OrderEntity cancelOrder(UUID id) {
        OrderEntity entity = findOrThrow(id);
        transitionTo(entity, OrderEntity.OrderStatus.CANCELLED);
        return orderRepository.save(entity);
    }

    @Transactional(readOnly = true)
    public Page<OrderResponse> getAllOrders(Pageable pageable) {
        return orderRepository.findAll(pageable)
                .map(e -> OrderResponse.from(e));
    }

    @Transactional
    public OrderResponse updateOrderById(UUID id, @Valid UpdateOrderRequest request) {
        OrderEntity order = findOrThrow(id);

        order.setName(request.orderName());
        order.setDescription(request.description());
        order.setPrice(request.price());
        order.setQuantity(request.quantity());

        return OrderResponse.from(order);
    }

    @Transactional
    public OrderResponse patchOrderById(UUID id, @Valid PatchOrderRequest request) {
        OrderEntity order = findOrThrow(id);

        if (request.orderName() != null) order.setName(request.orderName());
        if (request.description() != null) order.setDescription(request.description());
        if (request.price() != null) order.setPrice(request.price());
        if (request.quantity() != null) order.setQuantity(request.quantity());

        return OrderResponse.from(order);
    }

    @Transactional
    public void deleteOrderById(UUID id) {
        OrderEntity order = findOrThrow(id);

        orderRepository.delete(order);
    }
}
