package com.fooddelivery.repository;

import com.fooddelivery.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    List<Restaurant> findByCity(String city);
    List<Restaurant> findByCuisineType(String cuisineType);
    List<Restaurant> findByIsActive(boolean isActive);
    List<Restaurant> findByCityAndIsActive(String city, boolean isActive);
    Optional<Restaurant> findByName(String name);
}
