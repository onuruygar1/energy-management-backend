package com.energy.app; // DİKKAT: Burası senin paket isminle aynı olmalı (en üst satıra bak)

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // Tüm adreslere izin ver
                        .allowedOrigins("http://localhost:5173") // Sadece Frontend portuna izin ver
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // İzin verilen metodlar
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }
        };
    }
}