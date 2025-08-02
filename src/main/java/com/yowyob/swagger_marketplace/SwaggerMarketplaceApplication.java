package com.yowyob.swagger_marketplace;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Marketplace API", version = "v1"))
@ComponentScan(basePackages = {"com.yowyob.swagger_marketplace.controllers", "com.yowyob.swagger_marketplace.config", "com.yowyob.swagger_marketplace.dtos"})
public class SwaggerMarketplaceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SwaggerMarketplaceApplication.class, args);
    }

}
