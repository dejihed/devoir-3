package com.jihed.marquemicroservice.service;

import com.jihed.marquemicroservice.dto.MarqueDto;
import com.jihed.marquemicroservice.entities.Marque;
import com.jihed.marquemicroservice.repos.MarqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class MarqueServiceImpl implements MarqueService {
    @Autowired
    MarqueRepository marqueRepository;
    @Override
    public MarqueDto getMarqueByCode(String code) {
        Marque dep = marqueRepository.findBymarCode(code);
        MarqueDto marqueDto = new MarqueDto(
                dep.getId(),
                dep.getMarName(),
                dep.getMarCode()
        );
        return marqueDto;

    }
}
