package com.huertoHogar.backend.products.repository;

import com.huertoHogar.backend.products.model.entity.Product;
import com.huertoHogar.backend.products.model.enums.CategoryName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // ANTES: findByCategoryId(Long id);  <-- ESTO ES LO QUE ROMPE EL PROGRAMA

    // AHORA: Buscamos por el Enum directamente
    List<Product> findByCategory(CategoryName category);
}