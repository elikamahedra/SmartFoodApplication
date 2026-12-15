package com.em.service;

import com.em.entity.Food;
import com.em.entity.FoodOrder;

import java.util.List;

public interface FoodService {
    Food saveFood(Food food);

    List<Food> getAllFoods();

    Food getFoodById(Long foodId);

    Food updateFood(Long foodId, Food food);

    void deleteFood(Long foodId);
}
