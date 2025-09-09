package com.example.service_layer_demo.dto;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class PriceUpdateDto {

    @PositiveOrZero(message = "Fiyat sıfır veya daha büyük olmalıdır")
    private double price;
}