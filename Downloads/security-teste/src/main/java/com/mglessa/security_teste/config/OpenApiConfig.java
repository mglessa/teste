package com.mglessa.security_teste.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class OpenApiConfig {
	@Bean
	OpenAPI customOpenAPI() {
		return new OpenAPI().info(new Info().title("Start Project API")
				.description("RESTful API module for user management and system operations.").version("1.0.0")
				.contact(new Contact().name("Matheus Lessa").email("matheus.lessa@example.com"))
				.license(new License().name("Apache 2.0").url("https://www.apache.org/licenses/LICENSE-2.0.html")));
	}

	@Bean
	GroupedOpenApi restApi() {
		return GroupedOpenApi.builder().group("restfull-api").pathsToMatch("/users/**", "/other/**").build();
	}
}
