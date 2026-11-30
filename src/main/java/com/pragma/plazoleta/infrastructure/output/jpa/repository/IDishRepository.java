package com.pragma.plazoleta.infrastructure.output.jpa.repository;

import com.pragma.plazoleta.infrastructure.output.jpa.entity.DishEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IDishRepository extends JpaRepository<DishEntity, Long> {

    @Query("""
                SELECT d FROM DishEntity d
                WHERE (:categoryId IS NULL OR d.categoryId = :categoryId)
                  AND (:restaurantId IS NULL OR d.restaurantId = :restaurantId)
                  AND (:status IS NULL OR d.active = :status)
            """)
    List<DishEntity> findDishesByFilters(
            @Param("categoryId") Long categoryId,
            @Param("restaurantId") Long restaurantId,
            @Param("status") Boolean status
    );

    @Query("""
    SELECT d FROM DishEntity d
    WHERE (:categoryId IS NULL OR d.categoryId = :categoryId)
    AND (:restaurantId IS NULL OR d.restaurantId = :restaurantId)
    AND (:status IS NULL OR d.active = :status)
""")
    List<DishEntity> findByCategoryIdAndRestaurantIdAndActive(Long categoryId, Long restaurantId, Boolean status);

    @Query(value = """
    SELECT EXISTS (
        SELECT 1
        FROM dishes d
        INNER JOIN restaurants r ON d.restaurant_id = r.id
        WHERE d.id = :dishId
          AND r.owner_id = :userLoggedId
    )
    """, nativeQuery = true)
    boolean validateRestaurantOwnerByDishId(
            @Param("dishId") Long dishId,
            @Param("userLoggedId") Long userLoggedId
    );

}
