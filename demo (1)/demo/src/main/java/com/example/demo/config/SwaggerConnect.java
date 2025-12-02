package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConnect {

    public OpenAPI custonOpenAPI() {
        return new OpenAPI()
                .info(new io.swagger.v3.oas.models.info.Info()
                        .title("Employee Management API")
                        .version("1.0.0")
                        .description("API for managing employees in the system"));
    }
}
