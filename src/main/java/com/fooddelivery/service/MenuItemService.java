package com.fooddelivery.service;

import com.fooddelivery.dto.MenuItemDTO;
import com.fooddelivery.entity.MenuItem;
import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.exception.ResourceNotFoundException;
import com.fooddelivery.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final RestaurantService restaurantService;

    public MenuItem getMenuItemById(Long id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + id));
    }

    public List<MenuItem> getMenuItemsByRestaurant(Long restaurantId) {
        return menuItemRepository.findByRestaurantIdAndIsAvailable(restaurantId, true);
    }

    public List<MenuItem> getMenuItemsByCategory(Long restaurantId, String category) {
        return menuItemRepository.findByRestaurantIdAndCategory(restaurantId, category);
    }

    public MenuItem createMenuItem(MenuItemDTO dto) {
        Restaurant restaurant = restaurantService.getRestaurantById(dto.getRestaurantId());

        MenuItem menuItem = new MenuItem();
        menuItem.setName(dto.getName());
        menuItem.setDescription(dto.getDescription());
        menuItem.setPrice(dto.getPrice());
        menuItem.setCategory(dto.getCategory());
        menuItem.setVegetarian(dto.isVegetarian());
        menuItem.setAvailable(dto.isAvailable());
        menuItem.setPreparationTime(dto.getPreparationTime());
        menuItem.setRestaurant(restaurant);

        return menuItemRepository.save(menuItem);
    }

    public MenuItem updateMenuItem(Long id, MenuItemDTO dto) {
        MenuItem menuItem = getMenuItemById(id);
        menuItem.setName(dto.getName());
        menuItem.setDescription(dto.getDescription());
        menuItem.setPrice(dto.getPrice());
        menuItem.setCategory(dto.getCategory());
        menuItem.setVegetarian(dto.isVegetarian());
        menuItem.setAvailable(dto.isAvailable());
        menuItem.setPreparationTime(dto.getPreparationTime());

        return menuItemRepository.save(menuItem);
    }

    public void deleteMenuItem(Long id) {
        MenuItem menuItem = getMenuItemById(id);
        menuItem.setAvailable(false);
        menuItemRepository.save(menuItem);
    }

    public MenuItemDTO convertToDTO(MenuItem menuItem) {
        return new MenuItemDTO(
                menuItem.getItemId(),
                menuItem.getName(),
                menuItem.getDescription(),
                menuItem.getPrice(),
                menuItem.getCategory(),
                menuItem.isVegetarian(),
                menuItem.isAvailable(),
                menuItem.getPreparationTime(),
                menuItem.getRestaurant().getRestaurantId()
        );
    }

    public List<MenuItemDTO> convertToDTOList(List<MenuItem> menuItems) {
        return menuItems.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
}
