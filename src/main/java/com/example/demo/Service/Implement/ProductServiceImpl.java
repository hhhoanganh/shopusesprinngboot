package com.example.demo.Service.Implement;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.ProductDTO;
import com.example.demo.DTO.ProductVariantDTO;
import com.example.demo.Entity.Category;
import com.example.demo.Entity.Product;
import com.example.demo.Entity.ProductVariant;
import com.example.demo.Repository.CategoryRepository;
import com.example.demo.Repository.ProductRepository;
import com.example.demo.Service.ProductService;
import com.example.demo.Service.Mapper.ProductMapper;
import com.example.demo.Service.Mapper.ProductVariantMapper;
import com.example.demo.Service.Mapper.ResourceNotFoundException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {
    
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;
    private final ProductVariantMapper variantMapper;

    @Override
    public Page<ProductDTO> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(productMapper::toDtoWithCategory);
    }

    @Override
    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow();
        return productMapper.toDtoWithCategory(product);
    }

    @Override
    public ProductDTO createProduct(ProductDTO.CreateUpdate productDTO) {
        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow();
        
        Product product = productMapper.toEntity(productDTO);
        product.setCategory(category);
        
        Product savedProduct = productRepository.save(product);
        return productMapper.toDtoWithCategory(savedProduct);
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductDTO.CreateUpdate productDTO) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow();
        
        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow();
        
        productMapper.updateEntity(productDTO, existingProduct);
        existingProduct.setCategory(category);
        
        Product updatedProduct = productRepository.save(existingProduct);
        return productMapper.toDtoWithCategory(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow();
        productRepository.delete(product);
    }

    @Override
    public Page<ProductDTO> searchProducts(String keyword, Long categoryId, Pageable pageable) {
        if (categoryId != null) {
            return productRepository.findByNameContainingAndCategoryId(keyword, categoryId, pageable)
                    .map(productMapper::toDtoWithCategory);
        }
        return productRepository.findByNameContaining(keyword, pageable)
                .map(productMapper::toDtoWithCategory);
    }

    @Override
    public ProductDTO addVariant(Long productId, ProductVariantDTO.CreateUpdate variantDTO) {
        Product product = productRepository.findById(productId)
                .orElseThrow();
        
        ProductVariant variant = variantMapper.toEntity(variantDTO);
        variant.setProduct(product);
        
        product.getVariants().add(variant);
        Product updatedProduct = productRepository.save(product);
        
        return productMapper.toDtoWithCategory(updatedProduct);
    }

    @Override
    public ProductDTO updateVariant(Long productId, Long variantId, ProductVariantDTO.CreateUpdate variantDTO) {
        Product product = productRepository.findById(productId)
                .orElseThrow();
        
        ProductVariant variant = product.getVariants().stream()
                .filter(v -> v.getId().equals(variantId))
                .findFirst()
                .orElseThrow();
        
        variantMapper.updateEntity(variantDTO, variant);
        Product updatedProduct = productRepository.save(product);
        
        return productMapper.toDtoWithCategory(updatedProduct);
    }

    @Override
    public void deleteVariant(Long productId, Long variantId) {
        Product product = productRepository.findById(productId)
                .orElseThrow();
        
        boolean removed = product.getVariants().removeIf(v -> v.getId().equals(variantId));
        
        if (!removed) {
            throw new ResourceNotFoundException("Variant not found with id: " + variantId);
        }
        
        productRepository.save(product);
    }

}