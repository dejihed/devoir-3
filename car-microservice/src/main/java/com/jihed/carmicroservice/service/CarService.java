package com.jihed.carmicroservice.service;

import com.jihed.carmicroservice.dto.APIResponseDto;
import com.jihed.carmicroservice.dto.CarDto;

public interface CarService {
    APIResponseDto getCarById(Long id);
}
