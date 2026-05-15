package com.ecommerce.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("E-Commerce Product API")
                        .version("1.0")
                        .description("API RESTful para gestión de catálogo de productos. " +
                                     "Desarrollada con Spring Boot + H2 + Swagger/OpenAPI.")
                        .contact(new Contact()
                                .name("Programación Backend")
                                .email("contacto@ecommerce.com")));
    }
}
