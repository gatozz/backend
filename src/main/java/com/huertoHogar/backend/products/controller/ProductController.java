package com.huertoHogar.backend.products.controller;

import com.huertoHogar.backend.products.dto.ProductRequest;
import com.huertoHogar.backend.products.dto.ProductResponse;
import com.huertoHogar.backend.products.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Tag(name = "Gestión de Productos", description = "Endpoints para listar, crear, editar y eliminar productos del catálogo.") // <--- TÍTULO DE LA SECCIÓN
public class ProductController {

    private final ProductService productService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary = "Listar todo el catálogo", description = "Obtiene la lista pública de productos con sus categorías.") // <--- DESCRIPCIÓN 1
    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Crear un producto", description = "Requiere rol ADMIN. Crea un nuevo producto y lo asocia a una categoría existente.") // <--- DESCRIPCIÓN 2
    public void createProduct(@Valid @RequestBody ProductRequest request) {
        productService.createProduct(request);
    }

    @PostMapping("/batch")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Carga Masiva (Bulk Insert)", description = "Funcionalidad avanzada para insertar múltiples productos desde una lista JSON de una sola vez.") // <--- ¡AQUÍ PRESUMES!
    public void createBatch(@RequestBody List<ProductRequest> products) {
        productService.saveAll(products);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Actualizar producto", description = "Modifica los datos de un producto existente por su ID.")
    public void updateProduct(@PathVariable Long id, @RequestBody ProductRequest request) {
        productService.updateProduct(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminar producto", description = "Borra permanentemente un producto del catálogo.")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}