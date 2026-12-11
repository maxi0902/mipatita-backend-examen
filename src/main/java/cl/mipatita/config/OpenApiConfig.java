package cl.mipatita.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

/**
 * Swagger (archivo de la BASE): documentación interactiva en
 * http://localhost:8080/swagger-ui.html
 * El botón "Authorize" permite pegar un token JWT para probar las rutas de ADMIN.
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(title = "MiPatita API", version = "1.0",
                description = "Productos (CRUD) y autenticación con JWT"),
        security = @SecurityRequirement(name = "bearerAuth"))
@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT")
public class OpenApiConfig {
}
