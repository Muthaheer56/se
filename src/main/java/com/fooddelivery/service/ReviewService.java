package com.fooddelivery.service;

import com.fooddelivery.dto.ReviewDTO;
import com.fooddelivery.entity.Review;
import com.fooddelivery.exception.ResourceNotFoundException;
import com.fooddelivery.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public Review getReviewById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found with id: " + id));
    }

    public List<Review> getReviewsByRestaurant(Long restaurantId) {
        return reviewRepository.findByRestaurantIdOrderByCreatedAtDesc(restaurantId);
    }

    public List<Review> getReviewsByCustomer(Long customerId) {
        return reviewRepository.findByCustomerId(customerId);
    }

    public Review createReview(ReviewDTO dto) {
        Review review = new Review();
        review.setRating(dto.getRating());
        review.setComment(dto.getComment());
        review.setFoodQuality(dto.getFoodQuality());
        review.setDeliveryQuality(dto.getDeliveryQuality());

        return reviewRepository.save(review);
    }

    public ReviewDTO convertToDTO(Review review) {
        return new ReviewDTO(
                review.getReviewId(),
                review.getOrder().getOrderId(),
                review.getRestaurant().getRestaurantId(),
                review.getCustomer().getUserId(),
                review.getRating(),
                review.getComment(),
                review.getFoodQuality(),
                review.getDeliveryQuality()
        );
    }

    public List<ReviewDTO> convertToDTOList(List<Review> reviews) {
        return reviews.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
}
