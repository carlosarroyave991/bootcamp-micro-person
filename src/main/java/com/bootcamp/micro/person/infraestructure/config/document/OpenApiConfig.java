package com.bootcamp.micro.person.infraestructure.config.document;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.parameters.RequestBody;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Person API", version = "1.0", description = "API para gestión de personas y autenticación"))
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
    }

    @Bean
    public OpenApiCustomizer openApiCustomizer() {
        return openApi -> {
            // Auth endpoints
            openApi.path("/api/auth/register", new PathItem()
                    .post(new Operation()
                            .summary("Registro de persona")
                            .requestBody(new RequestBody()
                                    .content(new Content()
                                            .addMediaType("application/json", 
                                                    new MediaType().schema(new Schema<>()
                                                            .type("object")
                                                            .addProperty("name", new Schema<>().type("string").example("Juan Pérez"))
                                                            .addProperty("email", new Schema<>().type("string").example("juan@example.com"))
                                                            .addProperty("password", new Schema<>().type("string").example("123456"))
                                                            .addProperty("userRole", new Schema<>().type("string").example("participant"))
                                                            .addProperty("age", new Schema<>().type("integer").example(25))))))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse().description("Persona registrada exitosamente"))
                                    .addApiResponse("400", new ApiResponse().description("Datos inválidos o email ya existe")))));

            openApi.path("/api/auth/login", new PathItem()
                    .post(new Operation()
                            .summary("Autenticación de usuario")
                            .requestBody(new RequestBody()
                                    .content(new Content()
                                            .addMediaType("application/json", 
                                                    new MediaType().schema(new Schema<>()
                                                            .type("object")
                                                            .addProperty("email", new Schema<>().type("string").example("juan@example.com"))
                                                            .addProperty("password", new Schema<>().type("string").example("123456"))))))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Login exitoso")
                                            .content(new Content()
                                                    .addMediaType("application/json", 
                                                            new MediaType().schema(new Schema<>()
                                                                    .type("object")
                                                                    .addProperty("accessToken", new Schema<>().type("string"))))))
                                    .addApiResponse("401", new ApiResponse().description("Credenciales inválidas")))));

            // Person endpoints
            openApi.path("/api/persons/{id}", new PathItem()
                    .get(new Operation()
                            .summary("Obtener persona por ID")
                            .addParametersItem(new Parameter()
                                    .name("id")
                                    .in("path")
                                    .required(true)
                                    .schema(new Schema<>().type("integer").example(1)))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Persona encontrada")
                                            .content(new Content()
                                                    .addMediaType("application/json", 
                                                            new MediaType().schema(new Schema<>()
                                                                    .type("object")
                                                                    .addProperty("id", new Schema<>().type("integer"))
                                                                    .addProperty("name", new Schema<>().type("string"))
                                                                    .addProperty("email", new Schema<>().type("string"))
                                                                    .addProperty("userRole", new Schema<>().type("string"))
                                                                    .addProperty("age", new Schema<>().type("integer"))))))
                                    .addApiResponse("404", new ApiResponse().description("Persona no encontrada"))
                                    .addApiResponse("401", new ApiResponse().description("No autorizado")))));
        };
    }
}