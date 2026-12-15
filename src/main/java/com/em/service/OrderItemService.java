package com.em.service;

import com.em.entity.OrderItem;

import java.util.List;

public interface OrderItemService {
    OrderItem saveOrderItem(OrderItem orderItem);

    List<OrderItem> getAllOrderItems();

    OrderItem getOrderItemById(Long itemId);

    OrderItem updateOrderItem(Long itemId, OrderItem orderItem);

    void deleteOrderItem(Long itemId);
}
