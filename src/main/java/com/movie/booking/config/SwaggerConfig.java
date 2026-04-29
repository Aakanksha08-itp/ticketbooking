package com.movie.booking.config;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI movieTheaterOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Movie Booking Platform API")
                        .description("Movie ticket booking and show details API")
                        .version("v1.0"));
    }

}
