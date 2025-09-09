package com.example.service_layer_demo.service.impl;

import com.example.service_layer_demo.dto.ProductDto;
import com.example.service_layer_demo.mapper.ProductMapper;
import com.example.service_layer_demo.model.Product;
import com.example.service_layer_demo.repository.ProductRepository;
import com.example.service_layer_demo.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation; // <-- YENİ IMPORT
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    public ProductDto createProduct(ProductDto productDto) {
        Product product = productMapper.toEntity(productDto);
        Product savedProduct = productRepository.save(product);
        return productMapper.toDto(savedProduct);
    }

    @Override
    public Optional<ProductDto> getProductById(Long id) {
        return productRepository.findById(id).map(productMapper::toDto);
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream().map(productMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto productDto) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        existingProduct.setName(productDto.getName());
        existingProduct.setPrice(productDto.getPrice());
        Product updatedProduct = productRepository.save(existingProduct);
        return productMapper.toDto(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    // <-- YENİ EKLENEN METOT BURADA -->
    @Transactional(isolation = Isolation.READ_COMMITTED) // Test edeceğimiz izolasyon seviyesi
    @Override
    public void updatePriceWithDelay(Long id, double newPrice) {
        try {
            System.out.println(">>> Gecikmeli güncelleme işlemi BAŞLADI. Ürün ID: " + id);
            Product existingProduct = productRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            existingProduct.setPrice(newPrice);
            productRepository.save(existingProduct);
            System.out.println(">>> Fiyat güncellendi ama transaction henüz commit EDİLMEDİ.");

            System.out.println(">>> 10 saniye bekleniyor...");
            Thread.sleep(10000); // 10 saniye bekle

            System.out.println(">>> Bekleme bitti. Transaction şimdi commit EDİLECEK.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}