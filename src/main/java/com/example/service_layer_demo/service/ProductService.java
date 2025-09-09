package com.example.service_layer_demo.service;

import com.example.service_layer_demo.dto.ProductDto;
import java.util.List;
import java.util.Optional;


public interface ProductService {
    ProductDto createProduct(ProductDto productDto);
    Optional<ProductDto> getProductById(Long id);
    List<ProductDto> getAllProducts();
    ProductDto updateProduct(Long id, ProductDto productDto);
    void deleteProduct(Long id);
    void updatePriceWithDelay(Long id, double newPrice);

}