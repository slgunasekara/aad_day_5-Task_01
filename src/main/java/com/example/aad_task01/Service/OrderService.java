package com.example.aad_task01.Service;

import com.example.aad_task01.dto.GetOrderDetailsDTO;
import com.example.aad_task01.dto.OrderDTO;

import java.util.List;

public interface OrderService {
    void placeOrder(OrderDTO orderDTO);

//    List<OrderDTO> filterOrders(String customerName);
//
//    List<OrderDTO> getCustomerOrders(Long userId);
    List<GetOrderDetailsDTO> filterOrders(String customerName);

    List<GetOrderDetailsDTO> getCustomerOrders(Long userId);
}
