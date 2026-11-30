package com.pragma.plazoleta.domain.api;

import com.pragma.plazoleta.domain.model.Dish;

import java.util.List;

public interface IDishServicePort {

    Dish saveDish(Dish dish);

    void changeDishStatus(Long id, Long userLoggedId);

    List<Dish> getAllDishes();

    List<Dish> getDishesByCategoryIdAndRestaurantIdAndStatus(Long categoryId, Long restaurantId, Boolean status);

}
