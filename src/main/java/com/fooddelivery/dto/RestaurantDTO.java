package com.fooddelivery.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantDTO {
    private Long restaurantId;
    private String name;
    private String address;
    private String city;
    private String phoneNumber;
    private String description;
    private String cuisineType;
    private String openingTime;
    private String closingTime;
    private Double minimumOrderValue;
    private Double deliveryFee;
    private Double rating;
    private boolean isOpen;
    private boolean isActive;
}
