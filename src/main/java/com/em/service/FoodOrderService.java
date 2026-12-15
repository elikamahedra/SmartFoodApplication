package com.em.service;

import com.em.entity.FoodOrder;

import java.util.List;

public interface FoodOrderService {
    FoodOrder saveOrder(FoodOrder foodOrder);

    List<FoodOrder> getAllOrders();

    FoodOrder getOrderById(Long orderId);

    FoodOrder updateOrder(Long orderId, FoodOrder foodOrder);

    void deleteOrder(Long orderId);
    List<FoodOrder> getOrdersByFoodId(Long foodId);
}
