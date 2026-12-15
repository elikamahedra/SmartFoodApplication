package com.em.controller;

import com.em.entity.FoodOrder;
import com.em.service.FoodOrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class FoodOrderController {

    private final FoodOrderService foodOrderService;

    @PostMapping
    public ResponseEntity<FoodOrder> saveOrder(
            @Valid @RequestBody FoodOrder foodOrder) {

        return new ResponseEntity<>(
                foodOrderService.saveOrder(foodOrder),
                HttpStatus.CREATED);
    }

    @GetMapping
    public List<FoodOrder> getAllOrders() {
        return foodOrderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public FoodOrder getOrderById(
            @PathVariable Long id) {

        return foodOrderService.getOrderById(id);
    }

    @PutMapping("/{id}")
    public FoodOrder updateOrder(
            @PathVariable Long id,
            @RequestBody FoodOrder foodOrder) {

        return foodOrderService.updateOrder(id, foodOrder);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(
            @PathVariable Long id) {

        foodOrderService.deleteOrder(id);
        return "Order Deleted Successfully";
    }
    @GetMapping("/food/{foodId}")
    public ResponseEntity<List<FoodOrder>> getOrdersByFoodId(
            @PathVariable Long foodId) {

        return ResponseEntity.ok(
                foodOrderService.getOrdersByFoodId(foodId)
        );
    }
}