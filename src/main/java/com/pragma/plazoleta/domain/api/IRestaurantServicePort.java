package com.pragma.plazoleta.domain.api;

import com.pragma.plazoleta.domain.model.Restaurant;

import java.util.List;

public interface IRestaurantServicePort {

    Restaurant saveRestaurant(Restaurant restaurant, String roleName);

    Restaurant findRestaurantById(Long id);

    List<Restaurant> findAllRestaurants();

    void validateRestaurantOwner(Long restaurantOwnerUserRid, Long userLoggedId);
}
