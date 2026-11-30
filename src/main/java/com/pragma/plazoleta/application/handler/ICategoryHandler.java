package com.pragma.plazoleta.application.handler;

import com.pragma.plazoleta.application.dto.response.CategoryResponse;

import java.util.List;

public interface ICategoryHandler {

    List<CategoryResponse> getAllCategories();
}
