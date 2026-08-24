package com.smart.screener.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI smartResumeScreenerOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("AI Resume Analyzer REST API")
                        .description("AI-powered resume screening, semantic candidate-job matching, ranking, and shortlisting API.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("AI Resume Analyzer")
                                .email("contact@airesumeanalyzer.local")));
    }
}
