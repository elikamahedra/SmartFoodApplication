package com.em.repository;

import com.em.entity.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Long> {
    List<FoodOrder> findDistinctByOrderItems_Food_FoodId(Long foodId);
}
