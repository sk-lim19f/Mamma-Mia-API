package org.mammamia.common.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;

import java.util.Collections;
import java.util.List;

@Configuration
@OpenAPIDefinition(servers = {@Server(url = "/")})
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
            .info(apiInfo())
            .components(apiComponents())
            .security(securityRequirements());
    }

    private Info apiInfo() {
        return new Info()
            .title("Mamma-Mia")
            .description("Mamma-Mia API")
            .version("0.0.1-SNAPSHOT");
    }

    private Components apiComponents() {
        return new Components()
            .addSecuritySchemes(
                "bearerAuth",
                new SecurityScheme()
                    .type(SecurityScheme.Type.HTTP)
                    .scheme("bearer")
                    .bearerFormat("JWT")
                    .in(SecurityScheme.In.HEADER)
                    .name(HttpHeaders.AUTHORIZATION)
            );
    }

    private List<SecurityRequirement> securityRequirements() {
        return Collections.singletonList(new SecurityRequirement().addList("bearerAuth"));
    }
}
