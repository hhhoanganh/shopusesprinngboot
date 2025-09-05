package com.example.demo.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemDTO {
    private Long id;
    private Long productId;
    private String productName;
    private Double productPrice;
    private String productImage;
    private Long variantId;
    private String variantInfo;
    private Integer quantity;
    private String selectedColor;
    private String selectedSize;
    private Double subtotal;
    
    @Data
    public static class Create {
        @NotNull
        private Long productId;
        
        private Long variantId;
        
        @NotNull
        @Positive
        private Integer quantity;
        
        private String selectedColor;
        private String selectedSize;
    }
    
    @Data
    public static class Update {
        @NotNull
        @Positive
        private Integer quantity;
        
        private String selectedColor;
        private String selectedSize;
    }
}
