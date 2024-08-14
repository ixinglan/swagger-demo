package org.example.apitest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Tag;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//@Configuration
//@EnableSwagger2
public class Swagger2Config {

    @Bean
    public Docket api() {
        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .groupName("demo-api")
                .select()
                .apis(RequestHandlerSelectors.basePackage("org.example.apitest"))
                .paths(PathSelectors.ant("/api/**"))
                .build()
//                .tags(new Tag("Demo API", "Operations about user"))
                .produces(Stream.of(MediaType.APPLICATION_JSON_VALUE).collect(Collectors.toSet()))
                .consumes(Stream.of(MediaType.APPLICATION_JSON_VALUE).collect(Collectors.toSet()))
                .protocols(Stream.of("HTTP", "HTTPS").collect(Collectors.toSet()))
//                .pathMapping("/api")
                .enable(true);
    }

    private ApiInfo apiInfo() {
        return new ApiInfoBuilder()
                .title("API 文档")
                .description("API 文档描述")
                .version("V1.0")
                .build();
    }
}
