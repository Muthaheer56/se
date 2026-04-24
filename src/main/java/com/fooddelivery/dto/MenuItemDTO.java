package com.fooddelivery.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuItemDTO {
    private Long itemId;
    private String name;
    private String description;
    private Double price;
    private String category;
    private boolean isVegetarian;
    private boolean isAvailable;
    private Integer preparationTime;
    private Long restaurantId;
}
