package com.vedha.swagger;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Spring Boot JWT Security",
                version = "1.0",
                description = "Spring Boot JWT Security API Documentation",
                summary = "Spring Boot JWT Security API Documentation",
                contact = @Contact(name = "Vedha", email = "sarath1242000@gmail.com"),
                license = @License(name = "All rights reserved"),
                termsOfService = "All rights reserved"
        )
)
public class SwaggerConfig {
}
