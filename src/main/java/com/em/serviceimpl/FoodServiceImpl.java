package com.em.serviceimpl;

import com.em.entity.Food;
import com.em.entity.FoodOrder;
import com.em.exception.ResourceNotFoundException;

import com.em.repository.FoodRepository;
import com.em.service.FoodService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class FoodServiceImpl implements FoodService {

    private final FoodRepository foodRepository;

    @Override
    public Food saveFood(Food food) {

        log.info("Saving food");
        return foodRepository.save(food);
    }

    @Override
    public List<Food> getAllFoods() {

        return foodRepository.findAll();
    }

    public Food getFoodById(Long foodId) {

        return foodRepository.findById(foodId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Food not found with id : " + foodId));
    }

    @Override
    public Food updateFood(Long foodId,
                           Food food) {

        Food dbFood = getFoodById(foodId);

        dbFood.setFoodName(food.getFoodName());
        dbFood.setCategory(food.getCategory());
        dbFood.setPrice(food.getPrice());

        return foodRepository.save(dbFood);
    }

    @Override
    public void deleteFood(Long foodId) {

        foodRepository.delete(getFoodById(foodId));
    }
}