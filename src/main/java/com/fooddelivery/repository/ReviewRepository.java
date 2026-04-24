package com.fooddelivery.repository;

import com.fooddelivery.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByRestaurantId(Long restaurantId);
    List<Review> findByCustomerId(Long customerId);
    List<Review> findByOrderId(Long orderId);
    List<Review> findByRestaurantIdOrderByCreatedAtDesc(Long restaurantId);
}
