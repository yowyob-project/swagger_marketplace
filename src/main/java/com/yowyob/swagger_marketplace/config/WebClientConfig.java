package com.yowyob.swagger_marketplace.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient backendWebClient() {
        return WebClient.builder()
                .baseUrl("http://37.60.243.35:4010")
                .build();
    }
}
