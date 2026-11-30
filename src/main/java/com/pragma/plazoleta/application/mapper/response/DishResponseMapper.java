package com.pragma.plazoleta.application.mapper.response;

import com.pragma.plazoleta.application.dto.response.DishResponse;
import com.pragma.plazoleta.application.mapper.response.common.BasicIdNameResponseMapper;
import com.pragma.plazoleta.domain.model.Category;
import com.pragma.plazoleta.domain.model.Dish;
import com.pragma.plazoleta.domain.model.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        uses = BasicIdNameResponseMapper.class,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface DishResponseMapper {

    @Mapping(target = "id", source = "dish.id")
    @Mapping(target = "name", source = "dish.name")
    @Mapping(target = "description", source = "dish.description")
    DishResponse toDishResponse(
            Dish dish,
            Category category,
            Restaurant restaurant
    );
}