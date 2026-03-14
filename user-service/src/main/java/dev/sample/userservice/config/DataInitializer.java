package dev.sample.userservice.config;

import dev.sample.userservice.model.User;
import dev.sample.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository repository;

    @Override
    public void run(String... args) {

        if(repository.count() == 0){

            repository.save(User.builder()
                    .name("John Doe")
                    .email("john@example.com")
                    .build());

            repository.save(User.builder()
                    .name("Anna Smith")
                    .email("anna@example.com")
                    .build());

            repository.save(User.builder()
                    .name("David Lee")
                    .email("david@example.com")
                    .build());

            repository.save(User.builder()
                    .name("Sophia Kim")
                    .email("sophia@example.com")
                    .build());

            repository.save(User.builder()
                    .name("Michael Brown")
                    .email("michael@example.com")
                    .build());

        }
    }
}