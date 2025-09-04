package org.example;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "Legacy Application API",
        version = "1.0.0",
        description = "API documentation for upgraded legacy application"
))
public class OpenApiConfig {
}
