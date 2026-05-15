package com.ecommerce.api.repository;

import com.ecommerce.api.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Búsqueda por categoría (punto extra)
    Page<Product> findByCategory(String category, Pageable pageable);

    // Búsqueda por nombre que contenga el texto (punto extra)
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
