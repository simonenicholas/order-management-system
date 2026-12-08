package com.company.ordermanagementsystem.order;

import com.company.ordermanagementsystem.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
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
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest request) {
        return ResponseEntity.ok()
                .body(orderService.createOrder(request));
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
            @Valid @RequestBody OrderRequest orderRequest
    ) {
        return ResponseEntity.ok().body(orderService.updateOrderById(id, orderRequest));
    }

    @DeleteMapping("order/{id}")
    public ResponseEntity<String> deleteOrderById(@PathVariable UUID id) {
        orderService.deleteOrderById(id);
        return ResponseEntity.noContent().build();
    }
}
