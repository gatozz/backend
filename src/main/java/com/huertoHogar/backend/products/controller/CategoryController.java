package com.huertoHogar.backend.products.controller;

import com.huertoHogar.backend.products.model.enums.CategoryName;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/categories")
@CrossOrigin(origins = "http://localhost:3000")
@Tag(name = "Categorías", description = "Valores estáticos de categorías disponibles")
public class CategoryController {

    @GetMapping
    @Operation(summary = "Obtener categorías", description = "Devuelve la lista de Enums disponibles para usar en el select")
    public List<Map<String, String>> getAllCategories() {
        // Transformamos el Enum en una lista de objetos JSON:
        // [{ "id": "FRUTAS", "name": "Frutas" }, ...]

        List<Map<String, String>> categories = new ArrayList<>();

        for (CategoryName cat : CategoryName.values()) {
            Map<String, String> map = new HashMap<>();
            map.put("id", cat.name()); // El ID ahora es el string "FRUTAS"
            map.put("name", cat.name()); // El nombre visible también
            categories.add(map);
        }

        return categories;
    }
}