package com.example.Autoparts_warehouse.dto;

import com.example.Autoparts_warehouse.entity.Brand;
import com.example.Autoparts_warehouse.entity.Category;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record CreatePartRequest(
        @NotBlank String article,
        @NotNull Brand brand,
        @NotNull Category category,
        @DecimalMin("0.00") @NotNull BigDecimal price,
        @PositiveOrZero Integer quantity,
        String location
) {}
