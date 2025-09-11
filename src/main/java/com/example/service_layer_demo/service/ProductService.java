package com.example.service_layer_demo.service;

import com.example.service_layer_demo.dto.ProductDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    ProductDto createProduct(ProductDto productDto);
    ProductDto getProductById(Long id);
    Page<ProductDto> getAllProducts(Pageable pageable);

    ProductDto updateProduct(Long id, ProductDto productDto);

    void deleteProduct(Long id);

    void updatePriceWithDelay(Long id, double newPrice);
}