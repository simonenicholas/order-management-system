package com.company.ordermanagementsystem.order;

import com.company.ordermanagementsystem.exception.ResourceNotFoundException;
import com.company.ordermanagementsystem.order.dto.CreateOrderRequest;
import com.company.ordermanagementsystem.order.dto.OrderResponse;
import com.company.ordermanagementsystem.order.dto.PatchOrderRequest;
import com.company.ordermanagementsystem.order.dto.UpdateOrderRequest;
import jakarta.validation.Valid;
import org.hibernate.query.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {
    private final OrderService orderService;
    private final OrderRepository orderRepository;

    public OrderController(
            OrderService orderService,
            OrderRepository orderRepository
    ) {
        this.orderService = orderService;
        this.orderRepository = orderRepository;
    }

    @PostMapping("/order")
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        return ResponseEntity.ok()
                .body(orderService.createOrder(request));
    }

    @PostMapping("/order/{id}/confirm")
    public ResponseEntity<OrderEntity> confirmOrder(@PathVariable UUID id) {
        OrderEntity entity = orderService.confirmOrder(id);

        return ResponseEntity.ok(entity);
    }

    @PostMapping("/order/{id}/ship")
    public ResponseEntity<OrderEntity> shipOrder(@PathVariable UUID id) {
        OrderEntity entity = orderService.shipOrder(id);

        return ResponseEntity.ok(entity);
    }

    @PostMapping("/order/{id}/deliver")
    public ResponseEntity<OrderEntity> deliverOrder(@PathVariable UUID id) {
        OrderEntity entity = orderService.deliverOrder(id);

        return ResponseEntity.ok(entity);
    }

    @PostMapping("/order/{id}/cancel")
    public ResponseEntity<OrderEntity> cancelOrder(@PathVariable UUID id) {
        OrderEntity entity = orderService.cancelOrder(id);

        return ResponseEntity.ok(entity);
    }

    @GetMapping("/order/{id}")
    public OrderResponse getOrder(@PathVariable UUID id) {
        OrderEntity entity = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        return OrderResponse.from(entity);
    }

    @GetMapping("/orders")
    public Page<OrderResponse> getOrders(Pageable pageable) {
        return orderService.getAllOrders(pageable);
    }

    @PutMapping("/order/{id}")
    public ResponseEntity<OrderResponse> updateOrderById(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateOrderRequest orderRequest
    ) {
        return ResponseEntity.ok().body(orderService.updateOrderById(id, orderRequest));
    }

    @PatchMapping("order/{id}")
    public ResponseEntity<OrderResponse> patchOrderById(
            @PathVariable UUID id,
            @Valid @RequestBody PatchOrderRequest orderRequest
    ) {
        return ResponseEntity.ok().body(orderService.patchOrderById(id, orderRequest));
    }

    @DeleteMapping("order/{id}")
    public ResponseEntity<String> deleteOrderById(@PathVariable UUID id) {
        orderService.deleteOrderById(id);
        return ResponseEntity.noContent().build();
    }
}
