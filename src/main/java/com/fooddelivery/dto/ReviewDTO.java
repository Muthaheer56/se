package com.fooddelivery.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDTO {
    private Long reviewId;
    private Long orderId;
    private Long restaurantId;
    private Long customerId;
    private Integer rating;
    private String comment;
    private Integer foodQuality;
    private Integer deliveryQuality;
}
