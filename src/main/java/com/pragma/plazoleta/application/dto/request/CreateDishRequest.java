package com.pragma.plazoleta.application.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreateDishRequest {

    @NotBlank(message = "Campo obligatorio")
    private String name;
    @NotNull(message = "Campo obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    private BigDecimal price;
    @NotBlank(message = "Campo obligatorio")
    private String description;
    @NotBlank(message = "Campo obligatorio")
    private String imageUrl;
    @NotNull(message = "Campo obligatorio")
    private Long categoryId;
}
