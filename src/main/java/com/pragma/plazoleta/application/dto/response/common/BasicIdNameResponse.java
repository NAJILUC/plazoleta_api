package com.pragma.plazoleta.application.dto.response.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BasicIdNameResponse {

    private Long id;
    private String name;
    private String description;
}
