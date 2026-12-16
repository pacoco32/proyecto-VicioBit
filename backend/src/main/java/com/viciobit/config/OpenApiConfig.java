package com.viciobit.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import org.springframework.context.annotation.Configuration;

@Configuration //Identifica la clase de la configuracion

//Define la información general de nuestra API
@OpenAPIDefinition(
        //Establece el título, versión y descripción
        info = @Info(
                title = "VicioBit API",
                version = "V2",
                description = "API REST de la tienda de videojuegos VicioBit"
        ),
        //Aplica el esquema de autenticación a las operaciones documentadas
        security = @SecurityRequirement(name = "bearerAuth")
)
//Define la autenticación mediante Bearer Token
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
public class OpenApiConfig {
}