package com.pragma.plazoleta.application.dto.response;

import com.pragma.plazoleta.application.dto.response.common.BasicIdNameResponse;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class DishResponse {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String imageUrl;
    private Boolean isActive;
    private BasicIdNameResponse restaurant;
    private BasicIdNameResponse category;

}
