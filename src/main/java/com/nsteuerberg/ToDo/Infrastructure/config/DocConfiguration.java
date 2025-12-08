package com.nsteuerberg.ToDo.Infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DocConfiguration {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
            .info(new Info()
                    .title("Documentation of ToDo")
                    .version("0.0.2")
                    .description("Documentation API for task manager, can retrieve, update and save tasks")
                    .contact(new Contact()
                            .name("Nicolás Rodríguez Steuerberg")
                            .email("nico@example.com")
                    )
            );
    }
}
