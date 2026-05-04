package com.RentACarr.Car_Rental_Spring.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // tüm endpointler için geçerli
                        .allowedOrigins("http://localhost:4200") // frontend'in adresi
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // izin verilen HTTP metodları
                        .allowedHeaders("*") // tüm header'lara izin ver
                        .allowCredentials(true); // cookie/token gibi bilgileri aktarmaya izin ver
            }
        };
    }
}
