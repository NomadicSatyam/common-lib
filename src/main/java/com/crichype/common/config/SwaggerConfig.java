package com.crichype.common.config;

import com.crichype.common.constants.Constants;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.Arrays;
import java.util.stream.Collectors;

@Configuration
public class SwaggerConfig {
    @Value(Constants.APPLICATION_NAME)
    private String applicationName;

    @Bean
    public OpenAPI usersMicroserviceOpenAPI() {
        return new OpenAPI().info(new Info().title(applicationName)
                .description(formatName(applicationName)).version(Constants.SWAGGER_VERSION));
    }
    public static String formatName(String input) {
        String formattedName = Arrays.stream(input.split("-"))
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1))
                .collect(Collectors.joining(" "));
        return formattedName + " for HVP";
    }
}