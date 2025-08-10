package com.example.Orderservice.controllers;

import com.example.Orderservice.dto.PaymentRequestDTO;
import com.example.Orderservice.service.payment.IPaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
public class PaymentController {

    private final IPaymentService paymentService;

    public PaymentController(IPaymentService paymentService){
        this.paymentService = paymentService;
    }

    @PatchMapping
    public ResponseEntity<String> updateOrderStatus(@RequestBody PaymentRequestDTO paymentRequestDTO) {
        boolean updated = paymentService.updateOrderStatus(paymentRequestDTO);
        if (updated) {
            return ResponseEntity.ok("Order status updated successfully.");
        } else {
            return ResponseEntity.badRequest().body("Failed to update order status.");
        }
    }
}
