package com.pragma.plazoleta.application.handler;

import com.pragma.plazoleta.application.dto.request.CreateDishRequest;
import com.pragma.plazoleta.application.dto.response.DishResponse;
import com.pragma.plazoleta.application.mapper.request.DishRequestMapper;
import com.pragma.plazoleta.application.mapper.response.DishResponseMapper;
import com.pragma.plazoleta.domain.api.ICategoryServicePort;
import com.pragma.plazoleta.domain.api.IDishServicePort;
import com.pragma.plazoleta.domain.api.IRestaurantServicePort;
import com.pragma.plazoleta.domain.model.Category;
import com.pragma.plazoleta.domain.model.Dish;
import com.pragma.plazoleta.domain.model.Restaurant;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DishHandler implements IDishHandler {

    private final IDishServicePort dishServicePort;
    private final DishRequestMapper dishRequestMapper;
    private final DishResponseMapper dishResponseMapper;
    private final IRestaurantServicePort restaurantServicePort;
    private final ICategoryServicePort categoryServicePort;


    @Override
    public List<DishResponse> getDishesByCategoryIdAndRestaurantIdAndStatus(Long categoryId, Long restaurantId, Boolean status) {
        List<Category> categories = categoryServicePort.getAllCategories();
        List<Restaurant> restaurants = restaurantServicePort.findAllRestaurants();
        Map<Long, Category> categoriesById = categories.stream()
                .collect(Collectors.toMap(Category::getId, Function.identity()));

        Map<Long, Restaurant> restaurantsById = restaurants.stream()
                .collect(Collectors.toMap(Restaurant::getId, Function.identity()));
        return dishServicePort.getDishesByCategoryIdAndRestaurantIdAndStatus(categoryId, restaurantId, status)
                .stream()
                .map(d -> dishResponseMapper.toDishResponse(
                        d,
                        categoriesById.get(d.getCategoryId()),
                        restaurantsById.get(d.getRestaurantId())
                ))
                .toList();
    }

    @Override
    public List<DishResponse> getAllDishes() {
        List<Category> categories = categoryServicePort.getAllCategories();
        List<Restaurant> restaurants = restaurantServicePort.findAllRestaurants();
        return dishServicePort.getAllDishes()
                .stream()
                .map(d -> dishResponseMapper.toDishResponse(d,
                        categories.stream().filter(c -> c.getId().equals(d.getCategoryId())).toList().getFirst(),
                        restaurants.stream().filter(r -> r.getId().equals(d.getRestaurantId())).toList().getFirst()))
                .toList();
    }

    @Override
    public void changeDishStatus(Long id, Long userLoggedId) {
        dishServicePort.changeDishStatus(id, userLoggedId);
    }
}
