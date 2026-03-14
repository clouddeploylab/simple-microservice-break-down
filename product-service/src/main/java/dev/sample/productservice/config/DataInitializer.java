package dev.sample.productservice.config;

import dev.sample.productservice.model.Product;
import dev.sample.productservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ProductRepository repository) {
        return args -> {

            repository.save(new Product("Laptop", 1200));
            repository.save(new Product("Phone", 800));
            repository.save(new Product("Keyboard", 100));
            repository.save(new Product("Mouse", 50));
            repository.save(new Product("Monitor", 300));

        };
    }
}