package com.example.service_layer_demo.service.impl;

import com.example.service_layer_demo.dto.ProductDto;
import com.example.service_layer_demo.exception.ResourceNotFoundException;
import com.example.service_layer_demo.mapper.ProductMapper;
import com.example.service_layer_demo.model.Product;
import com.example.service_layer_demo.repository.ProductRepository;
import com.example.service_layer_demo.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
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
    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return productMapper.toDto(product);
    }

    @Override
    public Page<ProductDto> getAllProducts(Pageable pageable) {
        Page<Product> productPage = productRepository.findAll(pageable);
        return productPage.map(productMapper::toDto);
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto productDto) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        existingProduct.setName(productDto.getName());
        existingProduct.setPrice(productDto.getPrice());
        Product updatedProduct = productRepository.save(existingProduct);
        return productMapper.toDto(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    @Override
    public void updatePriceWithDelay(Long id, double newPrice) {
        try {
            System.out.println(">>> Gecikmeli güncelleme işlemi BAŞLADI. Ürün ID: " + id);
            Product existingProduct = productRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

            existingProduct.setPrice(newPrice);
            productRepository.save(existingProduct);
            System.out.println(">>> Fiyat güncellendi ama transaction henüz commit EDİLMEDİ.");

            System.out.println(">>> 10 saniye bekleniyor...");
            Thread.sleep(10000);

            System.out.println(">>> Bekleme bitti. Transaction şimdi commit EDİLECEK.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}