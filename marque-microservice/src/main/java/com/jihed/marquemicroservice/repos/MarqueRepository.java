package com.jihed.marquemicroservice.repos;

import com.jihed.marquemicroservice.entities.Marque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarqueRepository extends JpaRepository<Marque,
        Long> {
    Marque findBymarCode(String code);
}
