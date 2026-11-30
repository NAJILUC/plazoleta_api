package com.pragma.plazoleta.infrastructure.input.rest;

import com.pragma.plazoleta.application.dto.response.DishResponse;
import com.pragma.plazoleta.application.dto.response.common.BasicResponse;
import com.pragma.plazoleta.application.handler.IDishHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dishes")
@PreAuthorize("hasRole('PROPIETARIO')")
@RequiredArgsConstructor
public class DishRestController {

    private final IDishHandler dishHandler;

    @Operation(summary = "Get all dishes")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "All dishes returned",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BasicResponse.class)
                    )
            )
    })
    @GetMapping
    public ResponseEntity<BasicResponse<List<DishResponse>>> getAlldishes() {
        return ResponseEntity.ok(
                BasicResponse.of(dishHandler.getAllDishes())
        );
    }

    @Operation(summary = "Get dishes by category, restaurant or status")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "All dishes by category, restaurant or status returned",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BasicResponse.class)
                    )
            )
    })
    @GetMapping("/filter")
    public ResponseEntity<BasicResponse<List<DishResponse>>> getDishesByCategoryIdAndRestaurantIdAndStatus(
            @RequestParam(required = false) Long categoryId, @RequestParam(required = false) Long restaurantId, @RequestParam(required = false) Boolean status
    ) {
        return ResponseEntity.ok(
                BasicResponse.of(dishHandler.getDishesByCategoryIdAndRestaurantIdAndStatus(categoryId, restaurantId, status))
        );
    }
}
