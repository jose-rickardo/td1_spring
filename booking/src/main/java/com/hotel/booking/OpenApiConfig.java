package com.hotel.booking;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("STD24XXX")                                   // Remplacez par votre référence
                        .description("This is a specification of STD24XXX") // Remplacez par votre référence
                        .version("1.0.0"))
                .servers(List.of(
                        new Server().url("http://localhost:8000")
                ));
    }
}
