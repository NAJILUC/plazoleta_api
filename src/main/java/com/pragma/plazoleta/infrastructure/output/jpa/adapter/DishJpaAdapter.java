package com.pragma.plazoleta.infrastructure.output.jpa.adapter;

import com.pragma.plazoleta.domain.exception.UserNotOwnerException;
import com.pragma.plazoleta.domain.model.Dish;
import com.pragma.plazoleta.domain.spi.IDishPersistencePort;
import com.pragma.plazoleta.infrastructure.exceptions.DishNotFoundException;
import com.pragma.plazoleta.infrastructure.output.jpa.entity.DishEntity;
import com.pragma.plazoleta.infrastructure.output.jpa.mapper.DishEntityMapper;
import com.pragma.plazoleta.infrastructure.output.jpa.repository.IDishRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class DishJpaAdapter implements IDishPersistencePort {

    private final IDishRepository dishRepository;
    private final DishEntityMapper dishEntityMapper;

    @Override
    public Dish saveDish(Dish dish) {
        return dishEntityMapper.toDish(dishRepository.save(dishEntityMapper.toEntity(dish)));
    }

    @Override
    public void changeDishStatus(Long id) {
        Optional<DishEntity> dish = dishRepository.findById(id);
        if (dish.isEmpty()) {
            throw new DishNotFoundException("Dish not found");
        }
        DishEntity dishEntity = dish.get();
        dishEntity.setActive(!dishEntity.isActive());
        dishRepository.save(dishEntity);
    }

    @Override
    public List<Dish> getAllDishes() {
        return dishEntityMapper.toDishList(dishRepository.findAll());
    }

    @Override
    public List<Dish> getDishesByCategoryIdAndRestaurantIdAndStatus(Long categoryId, Long restaurantId, Boolean status) {
        return dishEntityMapper.toDishList(dishRepository.findByCategoryIdAndRestaurantIdAndActive(categoryId, restaurantId, status));
    }

    @Override
    public Dish getDishById(Long id) {
        Optional<DishEntity> dish = dishRepository.findById(id);
        if (dish.isEmpty()) {
            throw new DishNotFoundException("Dish not found");
        }
        return dishEntityMapper.toDish(dish.get());
    }

    @Override
    public void validateRestaurantOwnerByDishId(Long dishId, Long userLoggedI) {
        if(!dishRepository.validateRestaurantOwnerByDishId(dishId, userLoggedI)){
            throw new UserNotOwnerException("Role OWNER expected");
        }
    }
}
