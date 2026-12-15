package com.em.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.*;

@Entity
@Table(name="order_items")
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;

    @Min(1)
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name="order_id")
    private FoodOrder foodOrder;

    @ManyToOne
    @JoinColumn(name="food_id")
    private Food food;
}
