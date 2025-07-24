package com.example.demo.DTO;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductVariantDTO {
    private Long id;
    private String color;
    private String size;
    private Integer stockQuantity;
    
    @Data
    public static class CreateUpdate {
        private String color;
        private String size;
        
        @PositiveOrZero
        private Integer stockQuantity;
    }
}