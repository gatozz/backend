package com.huertoHogar.backend.products.dto;

import com.huertoHogar.backend.products.model.enums.CategoryName;
import jakarta.validation.constraints.NotNull;

public record ProductRequest(
        String name,
        Double price,
        String description,

        @NotNull(message = "La categoría es obligatoria")
        CategoryName category
) {}