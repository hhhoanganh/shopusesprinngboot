package com.example.demo.Service;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import com.example.demo.DTO.ProductDTO;
import com.example.demo.DTO.ProductVariantDTO;

public interface ProductService {
    Page<ProductDTO> getAllProducts(Pageable pageable);
    ProductDTO getProductById(Long id);
    ProductDTO createProduct(ProductDTO.CreateUpdate productDTO);
    ProductDTO updateProduct(Long id, ProductDTO.CreateUpdate productDTO);
    void deleteProduct(Long id);
    Page<ProductDTO> searchProducts(String keyword, Long categoryId, Pageable pageable);
    ProductDTO addVariant(Long productId, ProductVariantDTO.CreateUpdate variantDTO);
    ProductDTO updateVariant(Long productId, Long variantId, ProductVariantDTO.CreateUpdate variantDTO);
    void deleteVariant(Long productId, Long variantId);
}