package com.example.demo.DTO;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartDTO {
    private Long id;
    private Long userId;
    private String userEmail;
    private List<CartDTO> items;
    private Double totalPrice;
    private LocalDateTime createdAt;
    
    @Data
    public static class Create {
        @NotNull
        private Long userId;
    }
    
    @Data
    public static class Update {
        private List<CartDTO.Create> items;
    }
}