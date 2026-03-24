package com.example.search;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories(basePackages = "com.example.search.repository")
public class SmartSearchApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartSearchApplication.class, args);
    }
}
