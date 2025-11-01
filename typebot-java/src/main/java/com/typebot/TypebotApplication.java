package com.typebot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Main application class for Typebot Java.
 * 
 * This is the entry point for the Spring Boot application that provides
 * chatbot creation and execution capabilities.
 */
@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
@EnableTransactionManagement
public class TypebotApplication {

    public static void main(String[] args) {
        SpringApplication.run(TypebotApplication.class, args);
    }
}