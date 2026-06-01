package com.example.crudbackend;

import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrudBackendApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(CrudBackendApplication.class);
        application.setDefaultProperties(Map.of("server.port", "7777"));
        application.run(args);
    }
}
