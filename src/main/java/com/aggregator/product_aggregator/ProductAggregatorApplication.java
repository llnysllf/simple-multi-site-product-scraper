package com.aggregator.product_aggregator;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductAggregatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductAggregatorApplication.class, args);
	}

    @Bean
    public CommandLineRunner demo(ProductRepository repository) {
        return (args) -> {
            // Save a sample product to the database
            repository.save(new Product("Sample Book", "€19.99", "Test Site"));
            System.out.println("Saved a sample product to the database.");
        };
    }

}
