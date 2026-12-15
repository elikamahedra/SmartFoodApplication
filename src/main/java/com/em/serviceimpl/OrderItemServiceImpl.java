package com.em.serviceimpl;

import com.em.entity.OrderItem;
import com.em.exception.ResourceNotFoundException;
import com.em.repository.OrderItemRepository;
import com.em.service.OrderItemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderItemServiceImpl implements OrderItemService {

    private final OrderItemRepository orderItemRepository;

    @Override
    public OrderItem saveOrderItem(OrderItem orderItem) {

        return orderItemRepository.save(orderItem);
    }

    @Override
    public List<OrderItem> getAllOrderItems() {

        return orderItemRepository.findAll();
    }

    @Override
    public OrderItem getOrderItemById(Long itemId) {

        return orderItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order Item not found with id : " + itemId));
    }

    @Override
    public OrderItem updateOrderItem(Long itemId,
                                     OrderItem orderItem) {

        OrderItem dbItem = getOrderItemById(itemId);

        dbItem.setQuantity(orderItem.getQuantity());

        return orderItemRepository.save(dbItem);
    }

    @Override
    public void deleteOrderItem(Long itemId) {

        orderItemRepository.delete(
                getOrderItemById(itemId));
    }
}