package com.fooddelivery.service;

import com.fooddelivery.dto.OrderDTO;
import com.fooddelivery.dto.OrderItemDTO;
import com.fooddelivery.entity.*;
import com.fooddelivery.exception.BadRequestException;
import com.fooddelivery.exception.ResourceNotFoundException;
import com.fooddelivery.repository.OrderRepository;
import com.fooddelivery.repository.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final UserService userService;
    private final RestaurantService restaurantService;
    private final MenuItemService menuItemService;

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    public List<Order> getOrdersByCustomer(Long customerId) {
        return orderRepository.findByCustomerIdOrderByOrderedAtDesc(customerId);
    }

    public List<Order> getOrdersByRestaurant(Long restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId);
    }

    public List<Order> getOrdersByDeliveryAgent(Long agentId) {
        return orderRepository.findByDeliveryAgentId(agentId);
    }

    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    @Transactional
    public Order createOrder(OrderDTO dto) {
        User customer = userService.getUserById(dto.getCustomerId());
        Restaurant restaurant = restaurantService.getRestaurantById(dto.getRestaurantId());

        if (restaurant.getMinimumOrderValue() > 0 && dto.getSubtotal() < restaurant.getMinimumOrderValue()) {
            throw new BadRequestException("Order value is below minimum: " + restaurant.getMinimumOrderValue());
        }

        Order order = new Order();
        order.setCustomer(customer);
        order.setRestaurant(restaurant);
        order.setDeliveryAddress(dto.getDeliveryAddress());
        order.setSubtotal(dto.getSubtotal());
        order.setDeliveryFee(restaurant.getDeliveryFee());
        order.setTax(dto.getSubtotal() * 0.05);
        order.setTotalPrice(dto.getSubtotal() + order.getDeliveryFee() + order.getTax());
        order.setPaymentMethod(dto.getPaymentMethod());
        order.setStatus("PENDING");
        order.setPaymentStatus("PENDING");

        Order savedOrder = orderRepository.save(order);

        // Add order items
        for (OrderItemDTO itemDTO : dto.getOrderItems()) {
            MenuItem menuItem = menuItemService.getMenuItemById(itemDTO.getMenuItemId());
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(savedOrder);
            orderItem.setMenuItem(menuItem);
            orderItem.setQuantity(itemDTO.getQuantity());
            orderItem.setItemPrice(menuItem.getPrice());
            orderItem.setSubtotal(menuItem.getPrice() * itemDTO.getQuantity());
            orderItem.setSpecialInstructions(itemDTO.getSpecialInstructions());

            orderItemRepository.save(orderItem);
        }

        return savedOrder;
    }

    @Transactional
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = getOrderById(orderId);
        order.setStatus(status);
        if ("DELIVERED".equals(status)) {
            order.setDeliveredAt(LocalDateTime.now());
        }
        return orderRepository.save(order);
    }

    @Transactional
    public Order assignDeliveryAgent(Long orderId, Long agentId) {
        Order order = getOrderById(orderId);
        // In a real system, we would fetch the delivery agent
        // For now, we'll just assign the ID
        order.setStatus("OUT_FOR_DELIVERY");
        return orderRepository.save(order);
    }

    public OrderDTO convertToDTO(Order order) {
        return new OrderDTO(
                order.getOrderId(),
                order.getCustomer().getUserId(),
                order.getRestaurant().getRestaurantId(),
                order.getOrderItems().stream()
                        .map(oi -> new OrderItemDTO(
                                oi.getOrderItemId(),
                                oi.getMenuItem().getItemId(),
                                oi.getMenuItem().getName(),
                                oi.getQuantity(),
                                oi.getItemPrice(),
                                oi.getSubtotal(),
                                oi.getSpecialInstructions()
                        ))
                        .collect(Collectors.toList()),
                order.getSubtotal(),
                order.getDeliveryFee(),
                order.getTax(),
                order.getTotalPrice(),
                order.getDeliveryAddress(),
                order.getStatus(),
                order.getPaymentMethod(),
                order.getPaymentStatus(),
                order.getOrderedAt().toString(),
                order.getDeliveredAt() != null ? order.getDeliveredAt().toString() : null
        );
    }
}
