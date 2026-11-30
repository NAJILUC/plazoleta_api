package com.pragma.plazoleta.application.handler;


import com.pragma.plazoleta.application.dto.response.CategoryResponse;
import com.pragma.plazoleta.application.mapper.response.CategoryResponseMapper;
import com.pragma.plazoleta.domain.api.ICategoryServicePort;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryHandler implements ICategoryHandler {

    private final ICategoryServicePort categoryServicePort;
    private final CategoryResponseMapper categoryResponseMapper;

    @Override
    public List<CategoryResponse> getAllCategories() {
        return categoryResponseMapper.toCategoryResponseList(categoryServicePort.getAllCategories());
    }
}
