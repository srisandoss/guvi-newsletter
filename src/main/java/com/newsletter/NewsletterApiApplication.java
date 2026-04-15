package com.newsletter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class NewsletterApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(NewsletterApiApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(@Value("${spring.data.mongodb.database}") String db) {
        return args -> System.out.println("Mongo DB: " + db);
    }
}