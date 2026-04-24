package com.fooddelivery.service;

import com.fooddelivery.dto.RestaurantDTO;
import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.exception.ResourceNotFoundException;
import com.fooddelivery.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + id));
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findByIsActive(true);
    }

    public List<Restaurant> getRestaurantsByCity(String city) {
        return restaurantRepository.findByCityAndIsActive(city, true);
    }

    public List<Restaurant> getRestaurantsByCuisine(String cuisine) {
        return restaurantRepository.findByCuisineType(cuisine);
    }

    public Restaurant createRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    public Restaurant updateRestaurant(Long id, RestaurantDTO dto) {
        Restaurant restaurant = getRestaurantById(id);
        restaurant.setName(dto.getName());
        restaurant.setAddress(dto.getAddress());
        restaurant.setCity(dto.getCity());
        restaurant.setPhoneNumber(dto.getPhoneNumber());
        restaurant.setDescription(dto.getDescription());
        restaurant.setCuisineType(dto.getCuisineType());
        restaurant.setMinimumOrderValue(dto.getMinimumOrderValue());
        restaurant.setDeliveryFee(dto.getDeliveryFee());

        return restaurantRepository.save(restaurant);
    }

    public void deleteRestaurant(Long id) {
        Restaurant restaurant = getRestaurantById(id);
        restaurant.setActive(false);
        restaurantRepository.save(restaurant);
    }

    public RestaurantDTO convertToDTO(Restaurant restaurant) {
        return new RestaurantDTO(
                restaurant.getRestaurantId(),
                restaurant.getName(),
                restaurant.getAddress(),
                restaurant.getCity(),
                restaurant.getPhoneNumber(),
                restaurant.getDescription(),
                restaurant.getCuisineType(),
                restaurant.getOpeningTime().toString(),
                restaurant.getClosingTime().toString(),
                restaurant.getMinimumOrderValue(),
                restaurant.getDeliveryFee(),
                restaurant.getRating(),
                restaurant.isOpen(),
                restaurant.isActive()
        );
    }

    public List<RestaurantDTO> convertToDTOList(List<Restaurant> restaurants) {
        return restaurants.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
}
