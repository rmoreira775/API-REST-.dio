package com.dio.sdw2023.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI sdwOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Santander Dev Week 2023 - API")
                .version("1.0.0")
                .description("Documentação da API (perfil local)")
                .contact(new Contact().name("DIO").url("https://web.dio.me")));
    }
}
