package com.justiciaSpring.swagger;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Elex Crud",
        version = "1.0.0",
        description = "Esto es la documentacion de la API"
    )
)
public class OpenApiConfig {
    
}
