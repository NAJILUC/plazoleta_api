package com.pragma.plazoleta.application.handler;

import com.pragma.plazoleta.application.dto.request.CreateDishRequest;
import com.pragma.plazoleta.application.dto.request.CreateRestaurantRequest;
import com.pragma.plazoleta.application.dto.response.DishResponse;
import com.pragma.plazoleta.application.dto.response.RestaurantResponse;
import com.pragma.plazoleta.application.mapper.request.DishRequestMapper;
import com.pragma.plazoleta.application.mapper.request.RestaurantRequestMapper;
import com.pragma.plazoleta.application.mapper.response.DishResponseMapper;
import com.pragma.plazoleta.application.mapper.response.RestaurantResponseMapper;
import com.pragma.plazoleta.domain.api.*;
import com.pragma.plazoleta.domain.model.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class RestaurantHandler implements IRestaurantHandler {


    private final IUserServicePort userServicePort;
    private final IRoleServicePort roleServicePort;
    private final IRestaurantServicePort restaurantServicePort;
    private final RestaurantRequestMapper restaurantRequestMapper;
    private final RestaurantResponseMapper restaurantResponseMapper;
    private final DishHandler dishHandler;
    private final DishRequestMapper dishRequestMapper;
    private final IDishServicePort dishServicePort;
    private final DishResponseMapper dishResponseMapper;
    private final ICategoryServicePort categoryServicePort;

    @Override
    public RestaurantResponse saveRestaurant(CreateRestaurantRequest createRestaurantRequest) {
        User user = userServicePort.getUserById(createRestaurantRequest.getOwnerId());
        Role role = roleServicePort.getRoleById(user.getRoleId());
        Restaurant restaurant = restaurantRequestMapper.toRestaurant(createRestaurantRequest);
        restaurant.setOwnerId(user.getId());
        restaurant = restaurantServicePort.saveRestaurant(restaurant, role.getName());
        return restaurantResponseMapper.toRestaurantResponse(restaurant, user, role);
    }

    @Override
    public DishResponse saveDish(CreateDishRequest createDishRequest, Long restaurantId, Long userLoggedId) {
        Restaurant restaurant = restaurantServicePort.findRestaurantById(restaurantId);
        Category category = categoryServicePort.findById(createDishRequest.getCategoryId());

        Dish dish = dishRequestMapper.toDish(createDishRequest, restaurantId);
        restaurantServicePort.validateRestaurantOwner(restaurant.getOwnerId(), userLoggedId);
        dish = dishServicePort.saveDish(dish);
        return dishResponseMapper.toDishResponse(dish, category, restaurant);
    }
}
