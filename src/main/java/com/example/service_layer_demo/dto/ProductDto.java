package com.example.service_layer_demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductDto {

    private Long id;

    @NotBlank(message = "Ürün ismi boş olamaz")
    @Size(min = 2, max = 100, message = "Ürün ismi 2 ile 100 karakter arasında olmalıdır")
    private String name;

    @PositiveOrZero(message = "Fiyat sıfır veya daha büyük olmalıdır")
    private double price;
}