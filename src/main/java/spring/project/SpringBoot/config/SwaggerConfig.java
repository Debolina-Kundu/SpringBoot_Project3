package spring.project.SpringBoot.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "API",
        version = "Version 1.0",
        license = @License(
        name = "Apache 2.0", url = "https:/www.https://www.apache.org/licenses/LICENSE-2.0"
        ),
        description = "Spring Boot Restful API"
    )
)
public class SwaggerConfig {
    
}

