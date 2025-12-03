package com.huertoHogar.backend.products.repository;

import com.huertoHogar.backend.products.model.entity.Category;
import com.huertoHogar.backend.products.model.enums.CategoryName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Método útil para validar que no crees dos categorías con el mismo nombre
    boolean existsByName(String name);

    // Método por si alguna vez necesitas buscar la categoría por su nombre
    Optional<Category> findByName(CategoryName name);
}