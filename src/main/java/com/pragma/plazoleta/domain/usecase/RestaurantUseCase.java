package com.pragma.plazoleta.domain.usecase;

import com.pragma.plazoleta.domain.api.IRestaurantServicePort;
import com.pragma.plazoleta.domain.exception.UserNotOwnerException;
import com.pragma.plazoleta.domain.model.Dish;
import com.pragma.plazoleta.domain.model.Restaurant;
import com.pragma.plazoleta.domain.spi.IRestaurantPersistencePort;

import java.util.List;

public class RestaurantUseCase implements IRestaurantServicePort {

    private final IRestaurantPersistencePort restaurantPersistencePort;

    private static final String ROLE_OWNER = "PROPIETARIO";

    public RestaurantUseCase(IRestaurantPersistencePort restaurantPersistencePort) {
        this.restaurantPersistencePort = restaurantPersistencePort;
    }

    @Override
    public Restaurant saveRestaurant(Restaurant restaurant, String roleName) {
        if (!ROLE_OWNER.equals(roleName)) {
            throw new UserNotOwnerException("Role OWNER expected");
        }
        return restaurantPersistencePort.saveRestaurant(restaurant);
    }

    @Override
    public Restaurant findRestaurantById(Long id) {
        return restaurantPersistencePort.findRestaurantById(id);
    }

    @Override
    public List<Restaurant> findAllRestaurants() {
        return restaurantPersistencePort.findAllRestaurants();
    }

    @Override
    public void validateRestaurantOwner(Long restaurantOwnerUserRid, Long userLoggedId) {
        if (!restaurantOwnerUserRid.equals(userLoggedId)) {
            throw new UserNotOwnerException("El usuario logueado no es el propietario del restaurante");
        }
    }

}
