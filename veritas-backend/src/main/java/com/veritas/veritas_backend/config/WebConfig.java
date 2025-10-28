package com.veritas.veritas_backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // Această setare permite aplicației Vue (care va rula
        // pe porturi ca 8081, 5173 etc.) să facă cereri
        // către serverul nostru Spring.
        registry.addMapping("/api/**") // Permite accesul la toate endpoint-urile din /api/
                .allowedOrigins("*")   // Permite orice origine (pentru dezvoltare)
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }
}