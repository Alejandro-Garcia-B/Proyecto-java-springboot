package com.ecommerce.api.config;

import com.ecommerce.api.entity.Product;
import com.ecommerce.api.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    /**
     * Inserta productos de muestra al iniciar la aplicación.
     * Esto permite probar los endpoints de inmediato sin necesidad
     * de hacer POST primero.
     */
    @Bean
    public CommandLineRunner loadData(ProductRepository repository) {
        return args -> {
            repository.save(new Product("Laptop Gamer", "RTX 4060, 16GB RAM", 4500.0, 10, "Tecnologia"));
            repository.save(new Product("Mouse Inalámbrico", "DPI ajustable, batería 6 meses", 35.0, 50, "Periféricos"));
            repository.save(new Product("Teclado Mecánico", "Switch Blue, RGB retroiluminado", 120.0, 25, "Periféricos"));
            repository.save(new Product("Monitor 27\"", "4K IPS 144Hz", 850.0, 8, "Tecnologia"));
            repository.save(new Product("Audífonos Bluetooth", "Cancelación de ruido activa", 200.0, 30, "Audio"));
            repository.save(new Product("Silla Ergonómica", "Soporte lumbar ajustable", 650.0, 15, "Mobiliario"));
            System.out.println("✅ Datos de muestra cargados correctamente.");
        };
    }
}
