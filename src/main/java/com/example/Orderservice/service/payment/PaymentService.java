package com.example.Orderservice.service.payment;

import com.example.Orderservice.dto.PaymentRequestDTO;
import com.example.Orderservice.entity.Order;
import com.example.Orderservice.enums.OrderStatus;
import com.example.Orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PaymentService implements IPaymentService{

    private final OrderRepository orderRepository;

    public PaymentService(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }


    @Override
    public boolean updateOrderStatus(PaymentRequestDTO paymentRequestDTO) {
        Optional<Order> optionalOrder = orderRepository.findById(paymentRequestDTO.getOrderId());
        if(optionalOrder.isPresent()){
            Order order = optionalOrder.get();
            order.setStatus(OrderStatus.COMPLETED);
            orderRepository.save(order);
            return true;
        }
        return false;
    }
}
