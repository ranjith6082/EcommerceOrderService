package com.example.Orderservice.mapper;

import com.example.Orderservice.dto.OrderItemRequestDTO;
import com.example.Orderservice.entity.Order;
import com.example.Orderservice.entity.OrderItem;

public class OrderItemMapper {

    public static OrderItem OrderItemRequestDTOtoOrderItemEntity(OrderItemRequestDTO itemDTO, Order order, double pricePerUnit, double totalPrice){

        return OrderItem.builder()
                .productId(itemDTO.getProductId())
                .quantity(itemDTO.getQuantity())
                .pricePerUnit(pricePerUnit)
                .totalPrice(totalPrice)
                .order(order)
                .build();
    }
}
