package com.huertoHogar.backend.products.dto;

import com.huertoHogar.backend.products.model.enums.CategoryName;

public record ProductResponse(
        Long id,
        String name,
        Double price,
        String description,
        CategoryName category
) {}