package com.crud.taskmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class OpenapiConfig {
    

    @Bean
    public OpenAPI taskmanagementOpenApi() {
        return new OpenAPI().info(
                new Info().title("Task Management API").description("APIs for managing task, users, and assignments")
                        .version("v1.0").contact(new Contact().name("Backend Team").email("ars.code21@gmail.com"))
                        .license(new License().name("Company internal user")));
        
    }
}
