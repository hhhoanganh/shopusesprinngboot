package com.example.demo.DTO;

import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.Entity.Order.OrderStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO {
    private Long id;
    private Long userId;
    private String userEmail;
    private List<OrderItemDTO> items;
    private Double totalAmount;
    private String shippingAddress;
    private String paymentMethod;
    private OrderStatus status;
    private LocalDateTime orderDate;
    
    @Data
    public static class Create {
        @NotNull
        private Long userId;
        
        @NotEmpty
        private List<OrderItemDTO.Create> items;
        
        @NotBlank
        private String shippingAddress;
        
        @NotBlank
        private String paymentMethod;
    }
}