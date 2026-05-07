package com.example.backenddemo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collections;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        Server gatewayServer = new Server();

        gatewayServer.setUrl("http://localhost:8080");

        gatewayServer.setDescription("API Gateway");

        return new OpenAPI()
                .servers(Collections.singletonList(gatewayServer));
    }
}