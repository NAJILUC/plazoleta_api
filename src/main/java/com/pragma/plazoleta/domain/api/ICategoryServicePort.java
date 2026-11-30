package com.pragma.plazoleta.domain.api;

import com.pragma.plazoleta.domain.model.Category;

import java.util.List;
import java.util.Optional;

public interface ICategoryServicePort {

    Category findById(Long id);

    List<Category> getAllCategories();
}
