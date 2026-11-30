package com.pragma.plazoleta.application.mapper.request;

import com.pragma.plazoleta.application.dto.request.CreateDishRequest;
import com.pragma.plazoleta.domain.model.Dish;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface DishRequestMapper {

    default Dish toDish(CreateDishRequest createDishRequest, Long restaurantId) {
        return new Dish(
                null,
                createDishRequest.getName(),
                createDishRequest.getDescription(),
                createDishRequest.getPrice(),
                createDishRequest.getImageUrl(),
                true,
                null,
                null,
                createDishRequest.getCategoryId(),
                restaurantId
        );
    }

}
