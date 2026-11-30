package com.pragma.plazoleta.application.mapper.response.common;

import com.pragma.plazoleta.application.dto.response.common.BasicIdNameResponse;
import com.pragma.plazoleta.domain.model.Category;
import com.pragma.plazoleta.domain.model.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface BasicIdNameResponseMapper {

    BasicIdNameResponse toBasicIdNameResponse(Restaurant restaurant);

    BasicIdNameResponse toBasicIdNameResponse(Category category);
}
