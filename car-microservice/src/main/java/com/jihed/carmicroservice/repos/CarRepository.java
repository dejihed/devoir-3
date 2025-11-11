package com.jihed.carmicroservice.repos;

import com.jihed.carmicroservice.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long> {
}

