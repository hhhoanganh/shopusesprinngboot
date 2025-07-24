package com.example.demo.Service.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.example.demo.DTO.ProductVariantDTO;
import com.example.demo.Entity.ProductVariant;

@Mapper(componentModel = "spring")
public interface ProductVariantMapper {
    ProductVariantDTO toDto(ProductVariant variant);
    ProductVariant toEntity(ProductVariantDTO.CreateUpdate dto);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "product", ignore = true)
    void updateEntity(ProductVariantDTO.CreateUpdate dto, @MappingTarget ProductVariant entity);
}