package com.jihed.marquemicroservice;

import com.jihed.marquemicroservice.entities.Marque;
import com.jihed.marquemicroservice.repos.MarqueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MarqueMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MarqueMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(MarqueRepository marqueRepository) {
        return args -> {
            marqueRepository.save(Marque.builder()
                    .marName("volkswagen")
                    .marCode("vw")
                    .build());
            marqueRepository.save(Marque.builder()
                    .marName("mercedes")
                    .marCode("mc")
                    .build());
        };
    }

}
