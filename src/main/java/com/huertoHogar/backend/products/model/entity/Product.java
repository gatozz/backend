package com.huertoHogar.backend.products.model.entity;

import com.huertoHogar.backend.products.model.enums.CategoryName;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double price;
    private String description;

    // Eliminamos imageUrl si ya no la usas, o la dejas si quieres
    // private String imageUrl;

    // --- EL CAMBIO ESTÁ AQUÍ ---
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategoryName category;
}