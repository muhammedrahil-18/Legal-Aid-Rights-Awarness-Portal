package com.legalaid.portal.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI portalOpenApi() {
        final String schemeName = "bearerAuth";
        return new OpenAPI()
            .info(new Info()
                .title("Legal Aid & Rights Awareness Portal API")
                .version("1.0.0")
                .description(
                    "REST API for the Legal Aid & Rights Awareness Portal (India). "
                    + "Provides general legal awareness, free legal-aid information, official resources, "
                    + "FAQs, keyword-based search, rule-based chatbot responses, and awareness quiz. "
                    + "Disclaimer: General legal information only — not professional legal advice."
                ))
            .addSecurityItem(new SecurityRequirement().addList(schemeName))
            .components(new Components()
                .addSecuritySchemes(schemeName, new SecurityScheme()
                    .name(schemeName)
                    .type(SecurityScheme.Type.HTTP)
                    .scheme("bearer")
                    .bearerFormat("JWT")));
    }
}
