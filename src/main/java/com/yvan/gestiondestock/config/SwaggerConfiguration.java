package com.yvan.gestiondestock.config;

import org.springframework.context.annotation.Configuration;

import static com.yvan.gestiondestock.utils.Constants.APP_ROOT;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;

@Configuration
public class SwaggerConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Gestion de stock REST API")
                        .description("Gestion de stock API documentation")
                        .version("1.0"));
    }

    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
                .group("REST API V1")
                .packagesToScan("com.yvan.gestiondestock")
                .pathsToMatch(APP_ROOT + "/**")
                .build();
    }
}

