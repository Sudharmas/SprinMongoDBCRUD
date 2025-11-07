package com.spring.project.springmongodbproject;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringMongoDBprojectApplication {

//first do this then create redirect method
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Spring MongoDB API")
                        .version("1.0")
                        .description("REST API Documentation"));
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringMongoDBprojectApplication.class, args);
    }

}

