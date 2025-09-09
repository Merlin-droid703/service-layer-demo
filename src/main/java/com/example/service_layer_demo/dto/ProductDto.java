package com.example.service_layer_demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class ProductDto {

    private Long id;

    @NotBlank(message = "Ürün ismi boş olamaz")
    private String name;

    @PositiveOrZero(message = "Fiyat sıfır veya daha büyük olmalıdır")
    private double price;
}