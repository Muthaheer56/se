package com.fooddelivery.controller;

import com.fooddelivery.dto.OrderDTO;
import com.fooddelivery.entity.Order;
import com.fooddelivery.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrder(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(orderService.convertToDTO(order));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<OrderDTO>> getCustomerOrders(@PathVariable Long customerId) {
        List<Order> orders = orderService.getOrdersByCustomer(customerId);
        return ResponseEntity.ok(orders.stream()
                .map(orderService::convertToDTO)
                .collect(Collectors.toList()));
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<OrderDTO>> getRestaurantOrders(@PathVariable Long restaurantId) {
        List<Order> orders = orderService.getOrdersByRestaurant(restaurantId);
        return ResponseEntity.ok(orders.stream()
                .map(orderService::convertToDTO)
                .collect(Collectors.toList()));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderDTO>> getOrdersByStatus(@PathVariable String status) {
        List<Order> orders = orderService.getOrdersByStatus(status);
        return ResponseEntity.ok(orders.stream()
                .map(orderService::convertToDTO)
                .collect(Collectors.toList()));
    }

    @PostMapping
    public ResponseEntity<OrderDTO> createOrder(@RequestBody OrderDTO dto) {
        Order order = orderService.createOrder(dto);
        return new ResponseEntity<>(orderService.convertToDTO(order), HttpStatus.CREATED);
    }

    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<OrderDTO> updateOrderStatus(@PathVariable Long id, @PathVariable String status) {
        Order order = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(orderService.convertToDTO(order));
    }

    @PutMapping("/{id}/assign-delivery/{agentId}")
    public ResponseEntity<OrderDTO> assignDeliveryAgent(@PathVariable Long id, @PathVariable Long agentId) {
        Order order = orderService.assignDeliveryAgent(id, agentId);
        return ResponseEntity.ok(orderService.convertToDTO(order));
    }
}
