package com.fooddelivery.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDTO {
    private Long orderItemId;
    private Long menuItemId;
    private String itemName;
    private Integer quantity;
    private Double itemPrice;
    private Double subtotal;
    private String specialInstructions;
}
