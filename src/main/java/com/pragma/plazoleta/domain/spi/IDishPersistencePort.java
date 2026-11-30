package com.pragma.plazoleta.domain.spi;

import com.pragma.plazoleta.domain.model.Dish;

import java.util.List;

public interface IDishPersistencePort {

    Dish saveDish(Dish dish);

    void changeDishStatus(Long id);

    List<Dish> getAllDishes();

    List<Dish> getDishesByCategoryIdAndRestaurantIdAndStatus(Long categoryId, Long restaurantId, Boolean status);

    Dish getDishById(Long id);

    void validateRestaurantOwnerByDishId(Long dishId, Long userLoggedId);
}
