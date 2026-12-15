package com.em.serviceimpl;

import com.em.entity.FoodOrder;
import com.em.exception.ResourceNotFoundException;
import com.em.repository.FoodOrderRepository;
import com.em.service.FoodOrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class FoodOrderServiceImpl implements FoodOrderService {

    private final FoodOrderRepository foodOrderRepository;

    @Override
    public FoodOrder saveOrder(FoodOrder foodOrder) {

        return foodOrderRepository.save(foodOrder);
    }

    @Override
    public List<FoodOrder> getAllOrders() {

        return foodOrderRepository.findAll();
    }

    @Override
    public FoodOrder getOrderById(Long orderId) {

        return foodOrderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order not found with id : " + orderId));
    }

    @Override
    public FoodOrder updateOrder(Long orderId,
                                 FoodOrder foodOrder) {

        FoodOrder dbOrder = getOrderById(orderId);

        dbOrder.setOrderDate(foodOrder.getOrderDate());
        dbOrder.setStatus(foodOrder.getStatus());

        return foodOrderRepository.save(dbOrder);
    }

    @Override
    public void deleteOrder(Long orderId) {

        foodOrderRepository.delete(getOrderById(orderId));
    }
    @Override
    public List<FoodOrder> getOrdersByFoodId(Long foodId) {
        return foodOrderRepository
                .findDistinctByOrderItems_Food_FoodId(foodId);
    }
}