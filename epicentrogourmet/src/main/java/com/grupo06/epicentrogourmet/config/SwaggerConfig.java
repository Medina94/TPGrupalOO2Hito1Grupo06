package com.grupo06.epicentrogourmet.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI epicentroGourmetOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Epicentro Gourmet API Rest")
                        .description("Documentación de los endpoints API Rest de Epicentro Gourmet.")
                        .version("1.0.0"));
    }
}
