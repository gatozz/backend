package com.huertoHogar.backend.products.service;

import com.huertoHogar.backend.products.dto.ProductRequest;
import com.huertoHogar.backend.products.dto.ProductResponse;
import com.huertoHogar.backend.products.model.entity.Category;
import com.huertoHogar.backend.products.model.entity.Product;
import com.huertoHogar.backend.products.repository.CategoryRepository;
import com.huertoHogar.backend.products.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // Listar
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Crear
    public void createProduct(ProductRequest request) {
        Product product = Product.builder()
                .name(request.name())
                .price(request.price())
                .description(request.description())
                .category(request.category()) // Asignación directa del Enum
                .build();

        productRepository.save(product);
    }

    // Carga Masiva (Batch)
    @Transactional
    public void saveAll(List<ProductRequest> requests) {
        for (ProductRequest req : requests) {
            this.createProduct(req);
        }
    }

    // Actualizar
    public void updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        product.setName(request.name());
        product.setPrice(request.price());
        product.setDescription(request.description());
        product.setCategory(request.category()); // Directo

        productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Mapeo auxiliar
    private ProductResponse mapToResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getDescription(),
                product.getCategory() // Enviamos el Enum
        );
    }
}