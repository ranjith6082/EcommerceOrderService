package com.example.Orderservice.controllers;


import com.example.Orderservice.dto.CreateOrderResponseDTO;
import com.example.Orderservice.dto.OrderRequestDTO;
import com.example.Orderservice.dto.PaymentRequestDTO;
import com.example.Orderservice.service.order.IOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final IOrderService orderService;

    public OrderController(IOrderService orderService){
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<CreateOrderResponseDTO> createOrder(@RequestBody OrderRequestDTO request){
        CreateOrderResponseDTO order = orderService.createOrder(request);
        return ResponseEntity.ok(order);
    }




    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable Long id) {
        boolean updated = orderService.deleteOrder(id);
        if (updated) {
            return ResponseEntity.ok("Order deleted successfully.");
        } else {
            return ResponseEntity.badRequest().body("Failed to delete order details.");
        }
    }
}
