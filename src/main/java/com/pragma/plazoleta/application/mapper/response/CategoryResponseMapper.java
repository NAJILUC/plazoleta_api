package com.pragma.plazoleta.application.mapper.response;

import com.pragma.plazoleta.application.dto.response.CategoryResponse;
import com.pragma.plazoleta.domain.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface CategoryResponseMapper {

    List<CategoryResponse> toCategoryResponseList(List<Category> categories);
}
