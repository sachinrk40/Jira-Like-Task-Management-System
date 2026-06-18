package com.taskmanagement.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.*;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Jira Like Task Management System API")
                        .description("Enterprise-grade REST API for managing projects, tasks, users,\n" +
                                " comments, and audit activity — built with Spring Boot 3")
                        .version("v1.0.0")
                        .contact(new Contact()
                                        .name("Task Management Team")
                                        .email("support@taskmanagement.com"))
                )

                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation")
                        .url("https://github.com/sachinrk40/Jira-Like-Task-Management-System.git")
                );
    }

}