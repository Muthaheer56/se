package com.fooddelivery.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private Long orderId;
    private Long customerId;
    private Long restaurantId;
    private List<OrderItemDTO> orderItems;
    private Double subtotal;
    private Double deliveryFee;
    private Double tax;
    private Double totalPrice;
    private String deliveryAddress;
    private String status;
    private String paymentMethod;
    private String paymentStatus;
    private String orderedAt;
    private String deliveredAt;
}
