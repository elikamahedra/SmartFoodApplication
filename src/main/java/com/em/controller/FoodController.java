package com.em.controller;

import com.em.entity.Food;
import com.em.service.FoodService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
@RequiredArgsConstructor
public class FoodController {

    private final FoodService foodService;

    @PostMapping
    public ResponseEntity<Food> saveFood(
            @Valid @RequestBody Food food) {

        return new ResponseEntity<>(
                foodService.saveFood(food),
                HttpStatus.CREATED);
    }

    @GetMapping
    public List<Food> getAllFoods() {
        return foodService.getAllFoods();
    }

    @GetMapping("/{id}")
    public Food getFoodById(
            @PathVariable Long id) {

        return foodService.getFoodById(id);
    }

    @PutMapping("/{id}")
    public Food updateFood(
            @PathVariable Long id,
            @RequestBody Food food) {

        return foodService.updateFood(id, food);
    }

    @DeleteMapping("/{id}")
    public String deleteFood(
            @PathVariable Long id) {

        foodService.deleteFood(id);
        return "Food Deleted Successfully";
    }
}