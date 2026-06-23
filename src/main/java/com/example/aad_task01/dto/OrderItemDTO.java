package com.example.aad_task01.dto;

import com.example.aad_task01.entity.Item;
import com.example.aad_task01.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDTO {
    private Long orderItemId;
    private Order order;
    private Item item;
}
