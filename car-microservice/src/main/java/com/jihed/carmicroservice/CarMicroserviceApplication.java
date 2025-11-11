package com.jihed.carmicroservice;

import com.jihed.carmicroservice.entities.Car;
import com.jihed.carmicroservice.repos.CarRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@EnableFeignClients
@SpringBootApplication
public class CarMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CarRepository carRepository) {
        return args -> {
            carRepository.save(Car.builder()
                    .carName("cla180")
                    .carColor("noir")
                            .marCode("vw")
                    .build());

        };
    }

    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }


}
