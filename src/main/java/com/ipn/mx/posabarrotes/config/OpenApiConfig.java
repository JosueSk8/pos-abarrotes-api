package com.ipn.mx.posabarrotes.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI informacionApi() {
        return new OpenAPI().info(new Info()
                .title("API del Sistema de Punto de Venta - Abarrotes La Esperanza")
                .version("2.0.0")
                .description("API REST con el CRUD de las entidades del negocio, registro de ventas, "
                        + "gestión de archivos y envío de correos electrónicos."));
    }
}
