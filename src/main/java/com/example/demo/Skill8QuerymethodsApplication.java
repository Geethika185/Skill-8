package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Skill8QuerymethodsApplication {

    public static void main(String[] args) {
        SpringApplication.run(Skill8QuerymethodsApplication.class, args);
    }
    @Bean
    public CommandLineRunner run(ProductRepository repo) {
        return args -> {
            repo.save(new Product("Laptop", "Electronics", 60000));
            repo.save(new Product("Mobile", "Electronics", 20000));
            repo.save(new Product("Shirt", "Clothing", 1500));
            repo.save(new Product("Shoes", "Footwear", 3000));
            repo.save(new Product("Watch", "Accessories", 5000));
        };
    }
}