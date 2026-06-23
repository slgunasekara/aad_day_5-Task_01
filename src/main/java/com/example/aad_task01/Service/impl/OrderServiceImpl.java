package com.example.aad_task01.Service.impl;

import com.example.aad_task01.Repository.OrderRepository;
import com.example.aad_task01.Service.OrderService;
import com.example.aad_task01.dto.GetOrderDetailsDTO;
import com.example.aad_task01.dto.OrderDTO;
import com.example.aad_task01.entity.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    public void placeOrder(OrderDTO orderDTO) {
        try {
            Order order = new Order();


        } catch (Exception e) {
            log.error("Error while saving order",e);
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<GetOrderDetailsDTO> filterOrders(String customerName) {
        try {


        } catch (Exception e) {
            log.error("Error while filtering order",e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<GetOrderDetailsDTO> getCustomerOrders(Long userId) {
        return List.of();
    }


}
