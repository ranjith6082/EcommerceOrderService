package com.example.Orderservice.service.order;

import com.example.Orderservice.dto.CreateOrderResponseDTO;
import com.example.Orderservice.dto.OrderRequestDTO;
import com.example.Orderservice.dto.PaymentRequestDTO;

public interface IOrderService {

    CreateOrderResponseDTO createOrder(OrderRequestDTO requestDTO);

    boolean deleteOrder(Long id);
}
