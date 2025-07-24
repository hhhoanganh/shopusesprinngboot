package com.example.demo.DTO;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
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
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
    private Long categoryId;
    private String categoryName;
    private List<ProductVariantDTO> variants;
    
    // DTO for creating/updating product
    @Data
    public static class CreateUpdate {
        @NotBlank
        private String name;
        private String description;
        
        @NotNull
        @Positive
        private Double price;
        
        private String imageUrl;
        
        @NotNull
        private Long categoryId;
    }
}
