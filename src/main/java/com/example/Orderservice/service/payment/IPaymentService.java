package com.example.Orderservice.service.payment;

import com.example.Orderservice.dto.PaymentRequestDTO;

public interface IPaymentService {
    boolean updateOrderStatus(PaymentRequestDTO paymentRequestDTO);
}
