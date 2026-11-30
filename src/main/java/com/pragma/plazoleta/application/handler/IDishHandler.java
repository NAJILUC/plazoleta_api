package com.pragma.plazoleta.application.handler;

import com.pragma.plazoleta.application.dto.response.DishResponse;

import java.util.List;

public interface IDishHandler {

    List<DishResponse> getDishesByCategoryIdAndRestaurantIdAndStatus(Long categoryId, Long restaurantId, Boolean status);

    List<DishResponse> getAllDishes();

    void changeDishStatus(Long id, Long userLoggedId);

}
