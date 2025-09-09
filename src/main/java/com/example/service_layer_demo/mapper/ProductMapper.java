package com.example.service_layer_demo.mapper;

import com.example.service_layer_demo.dto.ProductDto;
import com.example.service_layer_demo.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto toDto(Product product);

    Product toEntity(ProductDto dto);
}