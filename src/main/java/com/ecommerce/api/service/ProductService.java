package com.ecommerce.api.service;

import com.ecommerce.api.entity.Product;
import com.ecommerce.api.exception.ProductNotFoundException;
import com.ecommerce.api.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Inyección por constructor (buena práctica)
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Lista todos los productos con paginación.
     */
    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    /**
     * Obtiene un producto por ID. Lanza excepción si no existe.
     */
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    /**
     * Crea un nuevo producto.
     */
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    /**
     * Actualiza un producto existente. Lanza excepción si no existe.
     */
    public Product updateProduct(Long id, Product productData) {
        Product existing = getProductById(id); // Lanza 404 si no existe

        existing.setName(productData.getName());
        existing.setDescription(productData.getDescription());
        existing.setPrice(productData.getPrice());
        existing.setStock(productData.getStock());
        existing.setCategory(productData.getCategory());

        return productRepository.save(existing);
    }

    /**
     * Elimina un producto por ID. Lanza excepción si no existe.
     */
    public void deleteProduct(Long id) {
        Product existing = getProductById(id); // Lanza 404 si no existe
        productRepository.delete(existing);
    }

    /**
     * Busca productos por categoría (punto extra).
     */
    public Page<Product> getProductsByCategory(String category, Pageable pageable) {
        return productRepository.findByCategory(category, pageable);
    }

    /**
     * Busca productos por nombre (punto extra).
     */
    public Page<Product> getProductsByName(String name, Pageable pageable) {
        return productRepository.findByNameContainingIgnoreCase(name, pageable);
    }
}
