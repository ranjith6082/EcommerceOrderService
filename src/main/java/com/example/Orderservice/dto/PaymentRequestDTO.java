package com.example.Orderservice.dto;
import com.example.Orderservice.enums.OrderStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentRequestDTO {

    private Long orderId;
    private OrderStatus status;
}
