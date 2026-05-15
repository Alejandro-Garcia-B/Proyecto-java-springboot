package com.ecommerce.api.controller;

import com.ecommerce.api.entity.Product;
import com.ecommerce.api.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@Tag(name = "Productos", description = "Operaciones CRUD para el catálogo de productos")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // ─────────────────────────────────────────────────────────
    // GET /products  →  Lista paginada de productos
    // ─────────────────────────────────────────────────────────
    @GetMapping
    @Operation(summary = "Listar productos",
               description = "Devuelve todos los productos con paginación. " +
                             "Opcionalmente filtra por categoría o nombre.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    })
    public ResponseEntity<Page<Product>> getAllProducts(
            @Parameter(description = "Número de página (inicia en 0)")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Cantidad de elementos por página")
            @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Filtrar por categoría (opcional)")
            @RequestParam(required = false) String category,
            @Parameter(description = "Filtrar por nombre (opcional)")
            @RequestParam(required = false) String name,
            @Parameter(description = "Campo de ordenamiento (ej: price, name)")
            @RequestParam(defaultValue = "id") String sortBy,
            @Parameter(description = "Dirección del ordenamiento: asc o desc")
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        if (category != null && !category.isBlank()) {
            return ResponseEntity.ok(productService.getProductsByCategory(category, pageable));
        }
        if (name != null && !name.isBlank()) {
            return ResponseEntity.ok(productService.getProductsByName(name, pageable));
        }
        return ResponseEntity.ok(productService.getAllProducts(pageable));
    }

    // ─────────────────────────────────────────────────────────
    // GET /products/{id}  →  Obtener producto por ID
    // ─────────────────────────────────────────────────────────
    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID",
               description = "Retorna un producto específico. Devuelve 404 si no existe.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Producto encontrado"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<Product> getProductById(
            @Parameter(description = "ID del producto") @PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // ─────────────────────────────────────────────────────────
    // POST /products  →  Crear producto
    // ─────────────────────────────────────────────────────────
    @PostMapping
    @Operation(summary = "Crear producto",
               description = "Crea un nuevo producto. Devuelve 201 si fue creado correctamente.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Producto creado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
        Product created = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ─────────────────────────────────────────────────────────
    // PUT /products/{id}  →  Actualizar producto
    // ─────────────────────────────────────────────────────────
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto",
               description = "Actualiza los datos de un producto existente. " +
                             "Devuelve 404 si no existe.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Producto actualizado correctamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<Product> updateProduct(
            @Parameter(description = "ID del producto") @PathVariable Long id,
            @Valid @RequestBody Product product) {
        return ResponseEntity.ok(productService.updateProduct(id, product));
    }

    // ─────────────────────────────────────────────────────────
    // DELETE /products/{id}  →  Eliminar producto
    // ─────────────────────────────────────────────────────────
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto",
               description = "Elimina un producto por ID. Devuelve 204 si fue eliminado. " +
                             "Devuelve 404 si no existe.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Producto eliminado correctamente"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<Void> deleteProduct(
            @Parameter(description = "ID del producto") @PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build(); // HTTP 204
    }
}
