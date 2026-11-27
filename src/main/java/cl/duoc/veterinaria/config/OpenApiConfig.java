package cl.duoc.veterinaria.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuracion de Swagger / OpenAPI 3 con soporte para Bearer JWT.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        final String schema = "bearerAuth";
        return new OpenAPI()
            .info(new Info()
                .title("API REST Veterinaria San Marcos - Rancagua")
                .version("1.0.0")
                .description("Documentación y pruebas de endpoints para evaluación EP3 - DSY1104 Desarrollo FullStack II (Forma A)")
                .contact(new Contact().name("Veterinaria San Marcos").email("contacto@veterinariasanmarcos.cl")))
            .components(new Components().addSecuritySchemes(schema,
                new SecurityScheme().type(SecurityScheme.Type.HTTP)
                    .scheme("bearer")
                    .bearerFormat("JWT")
                    .description("Ingresa el token JWT recibido en /auth/login para autorizar las solicitudes.")))
            .addSecurityItem(new SecurityRequirement().addList(schema));
    }
}
