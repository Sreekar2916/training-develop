package com.uniquehire.cafe.service;

import com.uniquehire.cafe.dto.OrderRequestDTO;
import com.uniquehire.cafe.dto.OrderResponseDTO;
import com.uniquehire.cafe.dto.ResponseDTO;
import com.uniquehire.cafe.model.Order;
import org.springframework.stereotype.Service;

import java.util.List;

public interface OrderService {
    public ResponseDTO createOrder(OrderRequestDTO request);
    public List<OrderResponseDTO> getAllOrders();
    public Order getOrderByID(Long id);

    OrderResponseDTO getOrderById(Long id);

    ResponseDTO updateOrder(Long id, OrderRequestDTO request);
}
