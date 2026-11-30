package com.pragma.plazoleta.application.handler;

import com.pragma.plazoleta.application.dto.request.CreateDishRequest;
import com.pragma.plazoleta.application.dto.request.CreateRestaurantRequest;
import com.pragma.plazoleta.application.dto.response.DishResponse;
import com.pragma.plazoleta.application.dto.response.RestaurantResponse;

public interface IRestaurantHandler {

    RestaurantResponse saveRestaurant(CreateRestaurantRequest createRestaurantRequest);

    DishResponse saveDish(CreateDishRequest createDishRequest, Long restaurantId, Long userLoggedId);
}
