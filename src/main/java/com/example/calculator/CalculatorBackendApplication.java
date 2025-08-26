package com.example.calculator;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CalculatorBackendApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(CalculatorBackendApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

    }
}
